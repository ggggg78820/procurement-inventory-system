package com.example.inventory.service;

import com.example.inventory.entity.Product;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;
import com.example.inventory.dto.ProductCreateRequest;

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

    public Product createProduct(ProductCreateRequest request) {

        // 第 1 步：檢查商品編號有沒有重複（BR-01）
        if (productRepository.existsByProductCode(request.getProductCode())) {
            throw new RuntimeException("商品編號已存在");
        }

        // 第 2 步：拿一張新的庫存卡，把點菜單的內容抄過去
        Product product = new Product();
        product.setProductCode(request.getProductCode());
        product.setName(request.getName());
        product.setUnit(request.getUnit());
        product.setSafetyStock(request.getSafetyStock());
        product.setStockQuantity(request.getStockQuantity());

        // 第 3 步：存進資料庫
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