package com.petstore.model;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "pet_id")
    private Pet pet;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    private String serviceType;
    private LocalDateTime date;
    private String status;

    /**
     * Get the appointment ID.
     * @return the appointment ID
     */
    public Long getId() { return id; }

    /**
     * Set the appointment ID.
     * @param id the appointment ID
     */
    public void setId(Long id) { this.id = id; }

    /**
     * Get the customer for the appointment.
     * @return the customer
     */
    public Customer getCustomer() { return customer; }

    /**
     * Set the customer for the appointment.
     * @param customer the customer
     */
    public void setCustomer(Customer customer) { this.customer = customer; }

    /**
     * Get the pet for the appointment.
     * @return the pet
     */
    public Pet getPet() { return pet; }

    /**
     * Set the pet for the appointment.
     * @param pet the pet
     */
    public void setPet(Pet pet) { this.pet = pet; }

    /**
     * Get the employee for the appointment.
     * @return the employee
     */
    public Employee getEmployee() { return employee; }

    /**
     * Set the employee for the appointment.
     * @param employee the employee
     */
    public void setEmployee(Employee employee) { this.employee = employee; }

    /**
     * Get the service type for the appointment.
     * @return the service type
     */
    public String getServiceType() { return serviceType; }

    /**
     * Set the service type for the appointment.
     * @param serviceType the service type
     */
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    /**
     * Get the appointment date.
     * @return the appointment date
     */
    public java.time.LocalDateTime getDate() { return date; }

    /**
     * Set the appointment date.
     * @param date the appointment date
     */
    public void setDate(java.time.LocalDateTime date) { this.date = date; }

    /**
     * Get the appointment status.
     * @return the appointment status
     */
    public String getStatus() { return status; }

    /**
     * Set the appointment status.
     * @param status the appointment status
     */
    public void setStatus(String status) { this.status = status; }
}
