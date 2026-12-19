# 資料庫設計

## ERD 關聯圖

```mermaid
erDiagram
    products {
    bigint id PK
    varchar product_code UK
    varchar name
    varchar unit
    int stock_quantity
    int safety_stock
    boolean active
    }
    suppliers {
    bigint id PK
    varchar supplier_code UK
    varchar name
    varchar contact_person
    varchar phone
    boolean active
    }
    purchase_orders {
    bigint id PK
    bigint product_id FK
    bigint supplier_id FK
    int quantity
    decimal unit_price
    varchar status
    datetime created_at
    }
    products ||--o{ purchase_orders : "被採購"
    suppliers ||--o{ purchase_orders : "供應"
```
