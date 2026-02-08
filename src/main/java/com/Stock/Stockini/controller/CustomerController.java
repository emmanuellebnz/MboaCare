package com.Stock.Stockini.controller;

import com.Stock.Stockini.dto.CustomerRequestDto;
import com.Stock.Stockini.dto.CustomerRestDTO;
import com.Stock.Stockini.entity.Customer;
import com.Stock.Stockini.service.customer.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping(path = "/add")
    public ResponseEntity<String> createNewCustomer(@RequestBody @Valid CustomerRequestDto customerRequestDto) {
        this.customerService.addCustomer(customerRequestDto);
        return ResponseEntity.status(200).body("Customer created Successfully");
    }

    @GetMapping(path = "get_customer_by_id/{idCustomer}")
    public ResponseEntity<CustomerRequestDto> getCustomer(@PathVariable String idCustomer) {
        return ResponseEntity.status(200).body(this.customerService.getCustomerById(idCustomer));
    }

    @GetMapping(path = "get_all_customer")
    public ResponseEntity<List<CustomerRestDTO>> getAllCustomer() {
        return ResponseEntity.status(200).body(this.customerService.getAllCustomer());
    }

    @PatchMapping(path = "/update_by_id/{idCustomer}")
    public ResponseEntity<String> updateCustomer(@RequestBody Customer customer, @PathVariable String idCustomer) {
        this.customerService.updateCustomer(idCustomer, customer);
        return ResponseEntity.status(202).body("Customer updated Successfully");
    }

    @DeleteMapping(path = "/delete_by_id/{idCustomer}")
    public ResponseEntity<String> deleteCustomer(@PathVariable String idCustomer) {
        this.customerService.deleteCustomer(idCustomer);
        return ResponseEntity.status(202).body("Customer deleted Successfully");
    }
}
