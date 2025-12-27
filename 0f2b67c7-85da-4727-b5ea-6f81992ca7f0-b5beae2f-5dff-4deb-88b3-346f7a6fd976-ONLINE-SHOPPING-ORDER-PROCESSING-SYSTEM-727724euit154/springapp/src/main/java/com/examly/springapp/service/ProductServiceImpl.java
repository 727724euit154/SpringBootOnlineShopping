package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
@Service
public class ProductServiceImpl implements ProductService{
    @Autowired
    ProductRepo repo;
    public Product storeProduct(Product p){
        return repo.save(p);
    }
    public Product getId(long productID){
    return repo.findById(productID)
          .orElseThrow(() -> new RuntimeException("Product not found"));
}

public Product updateProduct(long productId, Product p){
    Product y = getId(productId);
    y.setProductName(p.getProductName());
    y.setDescription(p.getDescription());
    y.setPrice(p.getPrice());
    y.setStockQuantity(p.getStockQuantity());
    return repo.save(y);
}
}
