package com.petstore.model;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String address;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<Pet> pets;

    // Getters and setters

    /**
     * Get the customer ID.
     * @return the customer ID
     */
    public Long getId() {
        return id;
    }
    /**
     * Set the customer ID.
     * @param id the customer ID
     */
    public void setId(Long id) {
        this.id = id;
    }
    /**
     * Get the customer name.
     * @return the customer name
     */
    public String getName() {
        return name;
    }
    /**
     * Set the customer name.
     * @param name the customer name
     */
    public void setName(String name) {
        this.name = name;
    }
    /**
     * Get the customer email.
     * @return the customer email
     */
    public String getEmail() {
        return email;
    }
    /**
     * Set the customer email.
     * @param email the customer email
     */
    public void setEmail(String email) {
        this.email = email;
    }
    /**
     * Get the customer phone.
     * @return the customer phone
     */
    public String getPhone() {
        return phone;
    }
    /**
     * Set the customer phone.
     * @param phone the customer phone
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }
    /**
     * Get the customer address.
     * @return the customer address
     */
    public String getAddress() {
        return address;
    }
    /**
     * Set the customer address.
     * @param address the customer address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Get the list of pets owned by the customer.
     * @return the list of pets
     */
    public List<Pet> getPets() {
        return pets;
    }

    /**
     * Set the list of pets owned by the customer.
     * @param pets the list of pets
     */
    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
}
