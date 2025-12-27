package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.service.CustomerReturnService;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {
    @Autowired
    CustomerReturnService service;
    @PostMapping
    public ResponseEntity<CustomerReturn> addCustomerReturn(@RequestBody CustomerReturn c){
        try{
            CustomerReturn ans=service.addCustomerReturn(c);
            return ResponseEntity.status(HttpStatus.CREATED).body(ans);
        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping
    public ResponseEntity<List<CustomerReturn>> getAllCustomer(){
        try{
            List<CustomerReturn> ans=service.getAllCustomer();
            return ResponseEntity.status(HttpStatus.OK).body(ans);
        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @GetMapping("/{customerReturnId}")
    public ResponseEntity<CustomerReturn> getById(@PathVariable int customerReturnId){
        try{
            CustomerReturn ans=service.getById(customerReturnId);
            return ResponseEntity.status(HttpStatus.OK).body(ans);
        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
}
