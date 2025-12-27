package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrderItem;
import com.examly.springapp.repository.PurchaseOrderItemRepo;
@Service
public class PurchaseOrderItemServiceImpl implements PurchaseOrderItemService {
    @Autowired
    PurchaseOrderItemRepo repo;
    
    public PurchaseOrderItem addPurchaseOrderItem(PurchaseOrderItem p){
        return repo.save(p);
    }
    public List<PurchaseOrderItem> getByOrderId(int purchaseOrderId){
        return repo.findByPurchaseOrder_PurchaseOrderId(purchaseOrderId);
    }
    
}
