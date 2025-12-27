package com.examly.springapp.service;




import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;

@Service
public interface SupplierService {
    Supplier addSupplier(Supplier s);
    List<Supplier> addAllSuppliers();
    Supplier getSupplierById(int supplierId);
    Supplier updateSupplier(int supplierId,Supplier s);


    
}
