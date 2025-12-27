package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;
@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {
    @Autowired
 PurchaseOrderRepo repo;
 public PurchaseOrder addOrder(PurchaseOrder p){
    return repo.save(p);
 }   
 public List<PurchaseOrder> getAllOrders(){
    return repo.findAll();
 }
 public PurchaseOrder getById(int purchaseOrderId){
    return repo.findById(purchaseOrderId).get();
 }
 public PurchaseOrder updateOrders(int purchaseOrderId,PurchaseOrder p){
    PurchaseOrder obj=getById(purchaseOrderId);
    obj.setOrderDate(p.getOrderDate());
    obj.setOrderNumber(p.getOrderNumber());
    obj.setStatus(p.getStatus());
    obj.setSupplier(p.getSupplier());
    return repo.save(obj);
    
 }
}
