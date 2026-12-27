package com.example.inventory.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductCreateRequest {

    @NotBlank(message = "商品編號不可空白")
    private String productCode;

    @NotBlank(message = "商品名稱不可空白")
    private String name;

    @NotBlank(message = "單位不可空白")
    private String unit;

    @NotNull(message = "庫存不可空白")
    @Min(value = 0, message = "庫存不可為負數")
    private Integer stockQuantity;

    @NotNull(message = "安全庫存不可空白")
    @Min(value = 0, message = "安全庫存不可為負數")
    private Integer safetyStock;

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Integer getSafetyStock() {
        return safetyStock;
    }

    public void setSafetyStock(Integer safetyStock) {
        this.safetyStock = safetyStock;
    }

}
