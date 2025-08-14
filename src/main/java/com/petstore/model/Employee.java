package com.petstore.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String role;
    private String email;
    private String phone;

    /**
     * Get the employee ID.
     * @return the employee ID
     */
    public Long getId() { return id; }

    /**
     * Set the employee ID.
     * @param id the employee ID
     */
    public void setId(Long id) { this.id = id; }

    /**
     * Get the employee name.
     * @return the employee name
     */
    public String getName() { return name; }

    /**
     * Set the employee name.
     * @param name the employee name
     */
    public void setName(String name) { this.name = name; }

    /**
     * Get the employee role.
     * @return the employee role
     */
    public String getRole() { return role; }

    /**
     * Set the employee role.
     * @param role the employee role
     */
    public void setRole(String role) { this.role = role; }

    /**
     * Get the employee email.
     * @return the employee email
     */
    public String getEmail() { return email; }

    /**
     * Set the employee email.
     * @param email the employee email
     */
    public void setEmail(String email) { this.email = email; }

    /**
     * Get the employee phone.
     * @return the employee phone
     */
    public String getPhone() { return phone; }

    /**
     * Set the employee phone.
     * @param phone the employee phone
     */
    public void setPhone(String phone) { this.phone = phone; }
}
