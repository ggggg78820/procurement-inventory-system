package com.example.inventory.service;

import com.example.inventory.entity.Product;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("無此ID"));
    }

    public Product createProduct(Product product) {

        // 第 1 步：從新商品拿出它的編號
        String code = product.getProductCode();

        // 第 2 步：拿這個編號去問倉庫管理員，有沒有重複
        boolean exists = productRepository.existsByProductCode(code);

        // 第 3 步：如果有重複，就丟出錯誤
        if (exists) {
            throw new RuntimeException("商品編號已存在");
        }

        // 第 4 步：安全庫存不可為負數
        if (product.getSafetyStock() < 0) {
            throw new RuntimeException("安全庫存量不可為負數");
        }

        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product product) {

        // 第 1 步：找出原本的商品
        Product existing = getProductById(id);

        // 第 2 步：安全庫存不可為負數
        if (product.getSafetyStock() < 0) {
            throw new RuntimeException("安全庫存量不可為負數");
        }

        // 第 3 步：只更新可以改的欄位
        existing.setName(product.getName());
        existing.setUnit(product.getUnit());
        existing.setSafetyStock(product.getSafetyStock());

        // 第 4 步：存回資料庫
        return productRepository.save(existing);
    }

    public Product deactivateProduct(Long id) {

        // 第 1 步：找出原本的商品
        Product existing = getProductById(id);

        // 第 2 步：還有庫存就不可停用（BR-17）
        if (existing.getStockQuantity() > 0) {
            throw new RuntimeException("商品尚有庫存，請先處理後再停用");
        }

        // TODO：STEP 7 完成後，補上待入庫採購單的檢查

        // 第 3 步：改成停用
        existing.setActive(false);

        // 第 4 步：存回資料庫
        return productRepository.save(existing);
    }

}