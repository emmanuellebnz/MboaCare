package com.Stock.Stockini.service.customer;

import com.Stock.Stockini.dto.CustomerRequestDto;
import com.Stock.Stockini.dto.CustomerRestDTO;
import com.Stock.Stockini.entity.Customer;

import java.util.List;

public interface CustomerService {
    void addCustomer(CustomerRequestDto customerRequestDto);
    CustomerRequestDto getCustomerById(String idCustomer);
    List<CustomerRestDTO> getAllCustomer();
    void updateCustomer(String idCustomer, Customer customer);
    void deleteCustomer(String idCustomer);

}
