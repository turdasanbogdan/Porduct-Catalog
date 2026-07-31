# Product Catalog API — Day 2

Self-contained Spring Boot REST API for a product catalog with search/filtering, built to demonstrate indexing decisions at scale, N+1 resolution, and DTO projections.

## Stack

Java 21 · Spring Boot · Spring Data JPA · PostgreSQL · Flyway · Docker Compose · JUnit 5 / Mockito / Testcontainers

## Running

```bash
docker compose up postgres -d   # DB in Docker
# run Day2Application from IDE — connects via localhost:5434
```

or fully containerized:
```bash
docker compose up --build       # app on localhost:8081
```

## Schema

- `categories` (id, name)
- `products` (id, name, description, price, stock, category_id FK)
- Indexes: `idx_products_name`, `idx_products_category_id`
- `CHECK (stock >= 0)` constraint
- Sequences use `allocationSize = 50` for batch-friendly ID generation (visible as gaps in IDs — expected)

## N+1 — identified & fixed

`GET /api/products` originally caused a separate query per distinct `category` when mapping `categoryName`. Fixed with `@EntityGraph(attributePaths = "category")` on the repository's `findAll()`, forcing a single JOIN query instead.

## Indexing — measured, not assumed

| Query | Rows | Seq Scan | Index Scan | Result |
|---|---|---|---|---|
| `category_id = 1` | 5,000 | ~0.5ms | ~0.2ms | Negligible — table fits in cache |
| `category_id = 1` | 200,000 | 23.2ms | 0.11ms | **~210x faster with index** |
| `name LIKE '%text%'` | any | used | not used | Leading wildcard can't use B-tree index |
| `name LIKE 'text%'` | any | — | usable | No leading wildcard → index-friendly |

**Takeaway:** indexes help at scale, not automatically — Postgres' query planner chooses based on cost, and small tables often favor Seq Scan regardless of indexes present.

## DTO Projection

`GET /api/products/summary` returns only `id`, `name`, `price` via an interface-based projection (`ProductSummaryProjection`), avoiding the full entity fetch (`description`, `stock`, `category_id`) for list views.

## API Endpoints

| Method | Path | Notes |
|---|---|---|
| POST | `/api/categories` | |
| GET | `/api/categories` | |
| POST | `/api/products` | |
| GET | `/api/products/{id}` | |
| GET | `/api/products?name=&categoryId=&minPrice=&maxPrice=` | |
| GET | `/api/products/summary` | Lightweight projection |
| PUT | `/api/products/{id}` | |
| DELETE | `/api/products/{id}` | |

## Testing

```bash
./mvnw test
```

- `ProductServiceTest` — Mockito unit tests
- `ProductControllerTest` — `@WebMvcTest`
- `ProductRepositoryTest` — `@DataJpaTest` + Testcontainers (real Postgres)
