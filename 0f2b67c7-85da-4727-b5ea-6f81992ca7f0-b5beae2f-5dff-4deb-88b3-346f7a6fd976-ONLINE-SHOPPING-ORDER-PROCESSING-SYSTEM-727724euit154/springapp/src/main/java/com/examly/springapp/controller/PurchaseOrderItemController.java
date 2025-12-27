package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.service.PurchaseOrderItemService;

@RestController

public class PurchaseOrderItemController {
    @Autowired
    PurchaseOrderItemService service;


    @PostMapping("api/purchase-order-items")
    public ResponseEntity<PurchaseOrderItem> addPurchaseOrderItem(@RequestBody PurchaseOrderItem p){
        try{
            PurchaseOrderItem ans=service.addPurchaseOrderItem(p);
            return ResponseEntity.status(HttpStatus.CREATED).body(ans);
        }
        catch(Exception obj){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }
    @GetMapping("/api/purchase-order-items/order/{purchaseOrderId}")
    public ResponseEntity<List<PurchaseOrderItem>> getByOrderId(@PathVariable int purchaseOrderId){
        List<PurchaseOrderItem> ans=service.getByOrderId(purchaseOrderId);
        return ResponseEntity.status(HttpStatus.OK).body(ans);
    }
    
}
