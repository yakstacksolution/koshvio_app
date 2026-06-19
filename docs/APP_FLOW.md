# App Flow

```text
Launch
  -> platform initializes dependencies
  -> animated Koshvio splash appears
  -> splash is removed from navigation history
  -> product list opens
  -> loading indicator appears
  -> products load and are sorted by rating
     -> success: product cards appear
     -> failure: error message and Retry appear

Product list
  -> Refresh: reloads products from the API and updates the cache
  -> Select product: opens product detail with its typed product ID

Product detail
  -> cached product is shown without another request when available
  -> otherwise the product is requested from the API
  -> failure: error message and Retry appear
  -> Back: returns to the existing product list
```

## Navigation Graph

```text
Splash (start destination)
    |
    | automatic after 1.8 seconds
    v
ProductList
    |
    | tap product(productId)
    v
ProductDetail(productId)
    |
    | back
    v
ProductList
```

There is currently one complete feature: browsing products and viewing product details.
Authentication, checkout, persistence, and offline synchronization are not implemented and
should only be added when their product requirements and API contracts are defined.
