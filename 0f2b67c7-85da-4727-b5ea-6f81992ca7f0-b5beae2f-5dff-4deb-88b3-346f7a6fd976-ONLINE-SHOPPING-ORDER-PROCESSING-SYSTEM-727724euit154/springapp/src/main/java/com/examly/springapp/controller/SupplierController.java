package com.examly.springapp.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;
import com.examly.springapp.service.SupplierService;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {
    @Autowired
    SupplierRepo repo1;
    @Autowired
    SupplierService service;
    @PostMapping
    public ResponseEntity<Supplier> addSupplier(@RequestBody Supplier s){
        try{
            Supplier ans=service.addSupplier(s);
            return ResponseEntity.status(HttpStatus.CREATED).body(ans);
        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping 
    public ResponseEntity<List<Supplier>> getAllSuppliers(){
        try{
            List<Supplier> ans=service.addAllSuppliers();
            return  ResponseEntity.status(HttpStatus.OK).body(ans);
        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @GetMapping("/{supplierId}")
    public ResponseEntity<Supplier> getSupplierById(@PathVariable int supplierId){
        try{
            Supplier ans=service.getSupplierById(supplierId);
            return ResponseEntity.status(HttpStatus.OK).body(ans);
        }
        
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @PutMapping("/{supplierId}")
    public ResponseEntity<Supplier> updateSupplier(@PathVariable int supplierId,@RequestBody Supplier s){
        try{
            Supplier ans=service.updateSupplier(supplierId, s);
            return ResponseEntity.status(HttpStatus.OK).body(ans);
        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
