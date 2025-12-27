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

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.service.ProductService;
import com.examly.springapp.service.PurchaseOrderService;

@RestController
@RequestMapping("/api/purchase-orders")
public class PurchaseOrderController {
    @Autowired
    PurchaseOrderService service;
    @PostMapping
    public ResponseEntity<PurchaseOrder> addPurchaseOrder(@RequestBody PurchaseOrder p){
        try{
            PurchaseOrder ans=service.addOrder(p);
            return ResponseEntity.status(HttpStatus.CREATED).body(ans);

        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping
    public ResponseEntity<List<PurchaseOrder>> getAllOrders(){
        try{
            List<PurchaseOrder> ans=service.getAllOrders();
            return ResponseEntity.status(HttpStatus.OK).body(ans);
        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @GetMapping("/{purchaseOrderId}")
    public ResponseEntity<PurchaseOrder> getById(@PathVariable int purchaseOrderId){
        try{
            PurchaseOrder ans=service.getById(purchaseOrderId);
            return ResponseEntity.status(HttpStatus.OK).body(ans);
        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @PutMapping("/{purchaseOrderId}")
    public ResponseEntity<PurchaseOrder> updateOrders(@PathVariable int purchaseOrderId,@RequestBody PurchaseOrder p){
        try{
            PurchaseOrder ans=service.updateOrders(purchaseOrderId,p);
            return ResponseEntity.status(HttpStatus.OK).body(ans);

        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
