package com.examly.springapp.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;
@Service
public class SupplierServiceImpl implements SupplierService {
    @Autowired
    SupplierRepo repo;
    public Supplier addSupplier(Supplier s){
        return repo.save(s); 
    }
    public List<Supplier> addAllSuppliers(){
        return repo.findAll();
    }
    public Supplier getSupplierById(int supplierId){
        return repo.findById(supplierId).get();
    }
    public Supplier updateSupplier(int supplierId,Supplier s){
        Supplier obj=getSupplierById(supplierId);
        obj.setSupplierName(s.getSupplierName());
        obj.setAddress(s.getAddress());
        obj.setEmail(s.getEmail());
        obj.setContactNumber(s.getContactNumber());
        return repo.save(obj);

    }
}
