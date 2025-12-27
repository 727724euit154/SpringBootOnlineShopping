package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;
@Service

public class CustomerReturnServiceImpl implements CustomerReturnService{
    @Autowired
    CustomerReturnRepo repo;
    public CustomerReturn addCustomerReturn(CustomerReturn c){
        return repo.save(c);
    }
    public List<CustomerReturn> getAllCustomer(){
        return repo.findAll();
    }
    public CustomerReturn getById(int customerReturnId){
        return repo.findById(customerReturnId).get();
    }
}
