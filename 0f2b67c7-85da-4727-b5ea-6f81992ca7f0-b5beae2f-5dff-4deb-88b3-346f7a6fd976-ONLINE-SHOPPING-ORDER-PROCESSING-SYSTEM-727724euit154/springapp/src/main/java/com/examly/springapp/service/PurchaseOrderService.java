package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.PurchaseOrder;
import com.examly.springapp.repository.PurchaseOrderRepo;

@Service
public interface PurchaseOrderService {
   PurchaseOrder addOrder(PurchaseOrder p);
   List<PurchaseOrder> getAllOrders();
   PurchaseOrder getById(int purchaseOrderId);
   PurchaseOrder updateOrders(int purchaseOrderId,PurchaseOrder p);

 
}
