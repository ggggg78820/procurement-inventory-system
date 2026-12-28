# 企業採購與庫存管理系統

> 開發中：商品管理 API 已完成，供應商、採購與庫存管理陸續開發中。

給中小企業使用的採購與庫存管理系統，用來取代 Excel 管理商品、供應商、採購單與庫存。

主要解決兩個問題：

- 採購紀錄與實際庫存數量不一致
- 商品低於安全庫存時，沒有即時提醒

## 使用技術

| 類別 | 技術 |
|---|---|
| 程式語言 | Java 21 |
| 後端框架 | Spring Boot 4、Spring Data JPA、Validation |
| 資料庫 | MySQL 8 |
| 專案建置 | Maven Wrapper |
| API 測試 | Postman |

## 開發進度

| 模組 | 狀態 |
|---|---|
| 需求分析、流程圖、資料庫設計 | 完成 |
| 商品管理 API | 完成 |
| 供應商管理 API | 未開始 |
| 採購單管理 API | 未開始 |
| 庫存管理 API（入庫、出庫、低庫存提醒） | 未開始 |
| 前端網頁 | 未開始 |

## 商品管理 API

| 方法 | 路徑 | 功能 | 成功狀態碼 |
|---|---|---|---|
| GET | `/api/products` | 查詢全部商品 | 200 |
| GET | `/api/products/{id}` | 查詢單一商品 | 200 |
| POST | `/api/products` | 新增商品 | 201 |
| PUT | `/api/products/{id}` | 修改名稱、單位、安全庫存 | 200 |
| PATCH | `/api/products/{id}/deactivate` | 停用商品 | 200 |

錯誤處理：

| 情況 | 狀態碼 |
|---|---|
| 欄位漏填或數量為負數 | 400，列出每個填錯的欄位 |
| 商品編號重複 | 400 |
| 停用仍有庫存的商品 | 400 |
| 找不到商品 | 404 |

## 設計重點

- **三層架構**：Controller 接收請求，Service 處理商業規則，Repository 存取資料庫。
- **以 DTO 接收資料**：使用者只能送出允許的欄位，無法透過 API 直接竄改庫存或商品編號。
- **庫存只能透過入庫與出庫改變**：不提供直接修改庫存的功能，確保每次變動都有來源。
- **停用取代刪除**：保留歷史資料，避免舊採購單找不到對應的商品。
- **統一例外處理**：以 `@RestControllerAdvice` 集中處理錯誤，回傳對應的狀態碼與訊息。

## 專案結構

```
src/main/java/com/example/inventory
├── controller   接收 API 請求
├── service      商業規則
├── repository   存取資料庫
├── entity       對應資料表
├── dto          接收使用者送來的資料
└── exception    統一例外處理
```

## 啟動方式

需要先安裝 JDK 21 以上版本與 MySQL 8。

1. 建立資料庫

```sql
CREATE DATABASE inventory_db CHARACTER SET utf8mb4;
```

2. 設定資料庫密碼並啟動（Windows PowerShell）

```powershell
$env:DB_PASSWORD="你的 MySQL 密碼"
.\mvnw.cmd spring-boot:run
```

資料庫帳號預設為 `root`，可用環境變數 `DB_USERNAME` 更改。

3. 啟動後開啟 `http://localhost:8080/api/products`

## 專案文件

- [需求規格書](docs/requirements.md)：使用者故事、18 條商業規則、採購單狀態轉換
- [流程圖](docs/workflow.md)：建立採購單、確認入庫、出庫
- [資料庫設計](docs/database.md)：ERD、資料字典、測試資料
