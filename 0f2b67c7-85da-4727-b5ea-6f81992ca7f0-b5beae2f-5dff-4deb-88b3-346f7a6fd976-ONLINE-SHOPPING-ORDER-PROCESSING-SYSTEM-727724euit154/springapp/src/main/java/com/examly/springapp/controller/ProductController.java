package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    ProductRepo repo;
    @Autowired
    ProductService s;
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product p){
        try{
        Product p1=s.storeProduct(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(p1);
        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping
    public ResponseEntity<List<Product>> set2(){
        List<Product> p= repo.findAll();
        if (p.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
        }
        return new ResponseEntity<>(p, HttpStatus.OK); 
    }
    @GetMapping("/{productId}")
    public ResponseEntity<Product> path(@PathVariable long  productId){
        try{
            Product pr=s.getId(productId);
            return ResponseEntity.status(HttpStatus.OK).body(pr);
        }
        catch(Exception obj){
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/{productId}")
public ResponseEntity<Product> updateProduct(@PathVariable long productId, @RequestBody Product p){
    try {
        Product ans =  s.updateProduct(productId, p);
        return ResponseEntity.status(HttpStatus.OK).body(ans);
    } catch(Exception obj) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}



    @DeleteMapping("/{id_student}")
    public String set4(){
        return " ";
    }
}
