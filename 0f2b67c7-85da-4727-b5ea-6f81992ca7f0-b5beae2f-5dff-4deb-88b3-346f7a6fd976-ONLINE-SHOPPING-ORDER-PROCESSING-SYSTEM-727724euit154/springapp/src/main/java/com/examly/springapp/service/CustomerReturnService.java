package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.CustomerReturn;
import com.examly.springapp.repository.CustomerReturnRepo;

@Service
public interface CustomerReturnService {
    CustomerReturn addCustomerReturn(CustomerReturn c);
    List<CustomerReturn> getAllCustomer();
    CustomerReturn getById(int customerReturnId);
    
}
