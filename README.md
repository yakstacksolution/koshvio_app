# Koshvio — Kotlin Multiplatform

A Kotlin Multiplatform + Compose Multiplatform app targeting **Android** and **iOS**, with a
shared UI and a shared, layered architecture.

## Architecture

Detailed references:

- [Architecture and technical flow](docs/ARCHITECTURE.md)
- [User-facing app flow](docs/APP_FLOW.md)

The project uses **Clean Architecture** with **feature-based packaging** and a
**unidirectional, MVI-flavored MVVM** presentation layer. Everything lives in `shared/` —
the platform apps are thin entry points.

```
shared/src/commonMain/kotlin/com/np/koshvio/
├── App.kt                      # Compose root: AppTheme { AppNavHost() }
├── Platform.kt                 # expect/actual platform info (sample)
├── core/                       # cross-feature building blocks
│   ├── domain/                 # AppResult<D,E>, AppError, DataError (typed errors, no exceptions)
│   ├── network/                # HttpClientFactory, safeCall() Ktor wrapper
│   └── presentation/           # DataError -> user message mapping
├── di/                         # Koin: InitKoin, CoreModule, expect/actual PlatformModule
├── ui/
│   ├── theme/                  # Material 3 theme (Color, Type, Theme)
│   ├── components/             # reusable UI (ErrorContent, …)
│   └── navigation/             # type-safe routes (Destination) + AppNavHost
└── feature/
    └── products/               # one self-contained feature, sliced by layer
        ├── data/               # remote data source, DTOs + mappers, repository impl
        ├── domain/             # model, repository interface, use cases
        ├── presentation/       # list/ & detail/: State, Action, ViewModel, Screen
        └── di/                 # ProductsModule (feature's Koin bindings)
```

**Layering rule:** `presentation → domain ← data`. The `domain` layer is pure Kotlin (no
Ktor/Compose). The `data` layer maps DTOs to domain models. Dependencies always point *inward*.

### Tech stack

| Concern            | Choice                                              |
| ------------------ | --------------------------------------------------- |
| UI                 | Compose Multiplatform + Material 3                  |
| State management   | `ViewModel` + `StateFlow`, unidirectional `Action`s |
| Navigation         | Compose Navigation (type-safe `@Serializable` routes) |
| Dependency injection | Koin (`koin-compose-viewmodel`)                   |
| Networking         | Ktor client (OkHttp on Android, Darwin on iOS)      |
| Serialization      | kotlinx.serialization                               |
| Concurrency        | kotlinx.coroutines                                  |
| Logging            | Kermit                                              |
| Error handling     | Typed `AppResult<D, E>` instead of exceptions       |

### How a request flows

`Screen` dispatches an `Action` → `ViewModel` calls a `UseCase` → `Repository` (interface) →
`RemoteDataSource` runs `safeCall { ktor }` → DTOs map to domain models → result surfaces as a
typed `AppResult` → `ViewModel` reduces it into immutable `State` → Compose recomposes.

The repository caches a successful product list for fast list-to-detail navigation. A user
refresh explicitly bypasses and replaces that cache.

The sample `products` feature loads from `https://fakestoreapi.com`.

### Adding a new feature

1. Create `feature/<name>/` with `data`, `domain`, `presentation`, `di` sub-packages.
2. Define the domain model, repository interface, and use case(s).
3. Implement the data source + repository; map DTOs to domain models.
4. Add `State`, `Action`, `ViewModel`, and `Screen`.
5. Create `<Name>Module` and register it in [InitKoin.kt](shared/src/commonMain/kotlin/com/np/koshvio/di/InitKoin.kt).
6. Add a `@Serializable` `Destination` and a `composable<...>` entry in [AppNavHost.kt](shared/src/commonMain/kotlin/com/np/koshvio/ui/navigation/AppNavHost.kt).

## Running the apps

- **Android:** `./gradlew :androidApp:assembleDebug` (or run from the IDE).
- **iOS:** open [/iosApp](./iosApp) in Xcode and run. Koin is started in `MainViewController`.

## Running tests

- Common/Android unit tests: `./gradlew :shared:testAndroidHostTest`
- iOS unit tests: `./gradlew :shared:iosSimulatorArm64Test`

Domain/presentation are testable with no platform runtime — see
[`GetProductsUseCaseTest`](shared/src/commonTest/kotlin/com/np/koshvio/feature/products/GetProductsUseCaseTest.kt)
and `FakeProductRepository`.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html).
