# Architecture and Technical Flow

Koshvio uses Kotlin Multiplatform and Compose Multiplatform so Android and iOS share
the UI, navigation, presentation logic, domain rules, networking, and dependency graph.
The native applications only own platform startup and the platform-specific Ktor engine.

## Structure

```text
androidApp/                 Android Application and Activity
iosApp/                     SwiftUI host and Xcode project
shared/src/commonMain/
  core/                     configuration, results, errors, networking
  di/                       application dependency graph
  feature/products/
    presentation/           screens, immutable state, actions, ViewModels
    domain/                 models, repository contracts, use cases
    data/                   DTOs, API source, repository implementation
  ui/                       navigation, theme, shared components
shared/src/androidMain/     OkHttp engine and Android platform code
shared/src/iosMain/         Darwin engine and iOS Compose controller
```

Dependencies point inward: `presentation -> domain <- data`. Platform entry points depend
on `shared`; shared business code never depends on an Android Activity or SwiftUI View.

## Request Flow

```text
User action
  -> Screen emits ProductListAction
  -> ViewModel guards duplicate work and updates StateFlow
  -> UseCase applies business rules
  -> ProductRepository contract
  -> Repository checks its in-memory cache
  -> RemoteDataSource uses the injected AppConfig and HttpClient
  -> OkHttp (Android) or Darwin (iOS)
  -> safeCall maps HTTP, transport, and decoding failures to DataError
  -> DTO maps to the framework-free domain model
  -> AppResult returns through the layers
  -> ViewModel reduces the result into immutable UI state
  -> Compose observes StateFlow and recomposes
```

The product list is cached in the repository. Opening a detail screen uses that cache and
avoids a second request. Explicit refresh bypasses the cache and replaces it. This cache is
process-local; persistent/offline storage should be a separate local data source when needed.

## Platform Startup

Android starts Koin in `HamroKarobarApplication`, provides the OkHttp engine, and renders
`App()` from `MainActivity`. iOS creates `MainViewController`, starts Koin, provides the
Darwin engine, and embeds the shared Compose controller in SwiftUI. Both continue through
the same `AppTheme -> AppNavHost` root.

## Adding a Feature

1. Add a feature package with `presentation`, `domain`, `data`, and `di` layers.
2. Define domain models and repository contracts before data implementations.
3. Expose user intents as actions and screen output as one immutable state object.
4. Register the feature module in `initKoin`.
5. Add a serializable destination and navigation entry.
6. Test business rules with a fake repository and data mapping/error edges separately.
