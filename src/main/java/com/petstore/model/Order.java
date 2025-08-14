package com.petstore.model;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "pet_id")
    private Pet pet;

    private LocalDate orderDate;
    private String status;
    private double totalAmount;

    /**
     * Get the order ID.
     * @return the order ID
     */
    public Long getId() { return id; }

    /**
     * Set the order ID.
     * @param id the order ID
     */
    public void setId(Long id) { this.id = id; }

    /**
     * Get the customer for the order.
     * @return the customer
     */
    public Customer getCustomer() { return customer; }

    /**
     * Set the customer for the order.
     * @param customer the customer
     */
    public void setCustomer(Customer customer) { this.customer = customer; }

    /**
     * Get the pet for the order.
     * @return the pet
     */
    public Pet getPet() { return pet; }

    /**
     * Set the pet for the order.
     * @param pet the pet
     */
    public void setPet(Pet pet) { this.pet = pet; }

    /**
     * Get the order date.
     * @return the order date
     */
    public java.time.LocalDate getOrderDate() { return orderDate; }

    /**
     * Set the order date.
     * @param orderDate the order date
     */
    public void setOrderDate(java.time.LocalDate orderDate) { this.orderDate = orderDate; }

    /**
     * Get the order status.
     * @return the order status
     */
    public String getStatus() { return status; }

    /**
     * Set the order status.
     * @param status the order status
     */
    public void setStatus(String status) { this.status = status; }

    /**
     * Get the total amount for the order.
     * @return the total amount
     */
    public double getTotalAmount() { return totalAmount; }

    /**
     * Set the total amount for the order.
     * @param totalAmount the total amount
     */
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}
