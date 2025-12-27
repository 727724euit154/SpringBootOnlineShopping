package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
@Service
public interface ProductService {
    Product storeProduct(Product p);
    Product getId(long productID);
    Product updateProduct(long productId, Product p);
    

}


