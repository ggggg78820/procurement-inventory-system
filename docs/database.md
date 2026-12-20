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

## 資料字典

### products（商品）
| 欄位 | 型態 | 可空白 | 預設值 | 說明 | 對應規則 |
|---|---|---|---|---|---|
| id | BIGINT | 否 | 自動產生 | 商品主鍵 | — |
| product_code | VARCHAR(30) | 否 | — | 商品編號，不可重複 | BR-01 |
| name | VARCHAR(100) | 否 | — | 商品名稱 | — |
| unit | VARCHAR(20) | 否 | — | 單位，例如箱、個 | — |
| stock_quantity | INT | 否 | 0 | 目前庫存，只能透過入庫和出庫改變 | BR-06、BR-08 |
| safety_stock | INT | 否 | 0 | 安全庫存，不可為負數 | BR-09、BR-14 |
| active | BOOLEAN | 否 | TRUE | 是否啟用 | BR-11、BR-16、BR-17 |

### suppliers（供應商）
| 欄位 | 型態 | 可空白 | 預設值 | 說明 | 對應規則 |
|---|---|---|---|---|---|
| id | BIGINT | 否 | 自動產生 | 供應商主鍵 | — |
| supplier_code | VARCHAR(30) | 否 | — | 供應商編號，不可重複 | BR-02 |
| name | VARCHAR(100) | 否 | — | 公司名稱 | — |
| contact_person | VARCHAR(50) | 否 | — | 聯絡人 | — |
| phone | VARCHAR(30) | 否 | — | 聯絡電話 | — |
| active | BOOLEAN | 否 | TRUE | 是否啟用 | BR-11、BR-18 |

### purchase_orders（採購單）
| 欄位 | 型態 | 可空白 | 預設值 | 說明 | 對應規則 |
|---|---|---|---|---|---|
| id | BIGINT | 否 | 自動產生 | 採購單主鍵 | — |
| product_id | BIGINT | 否 | — | 外鍵，連到 products.id | BR-11 |
| supplier_id | BIGINT | 否 | — | 外鍵，連到 suppliers.id | BR-11 |
| quantity | INT | 否 | — | 採購數量 | BR-03 |
| unit_price | DECIMAL(12,2) | 否 | — | 採購單價 | BR-04 |
| status | VARCHAR(20) | 否 | PENDING | 採購單狀態 | BR-07、BR-10、BR-13、BR-15 |
| created_at | DATETIME | 否 | 自動產生 | 建立時間 | — |

### 採購單狀態對照
| 資料庫的值 | 畫面顯示 |
|---|---|
| PENDING | 待入庫 |
| RECEIVED | 已入庫 |
| CANCELLED | 已取消 |

## 測試資料

### products
| product_code | name | unit | stock_quantity | safety_stock | active | 測試目的 |
|---|---|---|---|---|---|---|
| P001 | A4 影印紙 | 箱 | 20 | 10 | TRUE | 正常商品，用來測試建立採購單、入庫、出庫 |
| P002 | 包裝紙箱 | 個 | 5 | 15 | TRUE | 庫存 5 低於安全庫存 15，測試 BR-09 低庫存提醒 |
| P003 | 舊款原子筆 | 支 | 0 | 30 | FALSE | 已停用商品，測試 BR-11 不能建立採購單 |

### suppliers
| supplier_code | name | contact_person | phone | active | 測試目的 |
|---|---|---|---|---|---|
| S001 | 範例文具有限公司 | 陳先生 | 04-00000001 | TRUE | 正常供應商，用來測試建立採購單、入庫、BR-18 |
| S002 | 測試包材股份有限公司 | 黃先生 | 04-00000002 | FALSE | 已停用供應商，測試 BR-11 不能建立採購單 |