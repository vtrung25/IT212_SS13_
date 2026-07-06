package com.technova.shop.service;

import com.technova.shop.dto.ProductDTO;
import com.technova.shop.entity.Product;
import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(String category);
    Product getProductById(Long id);
    Product createProduct(ProductDTO dto);
    Product updateProduct(Long id, ProductDTO dto);
    void deleteProduct(Long id);
}
