package com.petstore.dto;

import com.petstore.model.Customer;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Data Transfer Object for Customer.
 */
public class CustomerDTO {
    public Long id;
    public String name;
    public String email;
    public String phone;
    public String address;
    public List<PetDTO> pets;

    public CustomerDTO(Customer customer) {
        this.id = customer.getId();
        this.name = customer.getName();
        this.email = customer.getEmail();
        this.phone = customer.getPhone();
        this.address = customer.getAddress();
        if (customer.getPets() != null) {
            this.pets = customer.getPets().stream().map(PetDTO::new).collect(Collectors.toList());
        }
    }
}