package com.petstore.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petstore.dto.CustomerDTO;
import com.petstore.model.Customer;
import com.petstore.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;


    /**
     * Retrieve all customers.
     * @return list of all customers as DTOs
     */
    @GetMapping
    public List<CustomerDTO> getAllCustomers() {
        return customerService.getAllCustomers().stream()
            .map(CustomerDTO::new)
            .collect(Collectors.toList());
    }


    /**
     * Retrieve a customer by ID.
     * @param id the customer ID
     * @return the customer DTO if found, or a 404 message if not
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Long id) {
        Optional<Customer> customer = customerService.getCustomerById(id);
        if (customer.isPresent()) {
            return ResponseEntity.ok(new CustomerDTO(customer.get()));
        } else {
            return ResponseEntity.status(404)
                .body("Sorry, a customer with that ID does not exist in the database.");
        }
    }


    /**
     * Create a new customer.
     * @param customer the customer to create
     * @return the created customer DTO
     */
    @PostMapping
    public CustomerDTO createCustomer(@RequestBody Customer customer) {
        return new CustomerDTO(customerService.saveCustomer(customer));
    }


    /**
     * Update an existing customer's information.
     * @param id the customer ID
     * @param customerDetails the updated customer information
     * @return the updated customer DTO if found, or a 404 message if not
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Long id, @RequestBody Customer customerDetails) {
        Optional<Customer> customer = customerService.getCustomerById(id);
        if (customer.isPresent()) {
            Customer c = customer.get();
            c.setName(customerDetails.getName());
            c.setEmail(customerDetails.getEmail());
            c.setPhone(customerDetails.getPhone());
            c.setAddress(customerDetails.getAddress());
            return ResponseEntity.ok(new CustomerDTO(customerService.saveCustomer(c)));
        } else {
            return ResponseEntity.status(404)
                .body("Sorry, a customer with that ID does not exist in the database.");
        }
    }


    /**
     * Delete a customer by ID.
     * @param id the customer ID
     * @return 204 No Content if deleted
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
}
