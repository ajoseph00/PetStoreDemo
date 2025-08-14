package com.petstore.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String species;
    private String breed;
    private int age;
    private String gender;
    private double price;
    private String status; // available, sold, adopted
    private String description;
    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    @JsonBackReference
    private Customer owner;

    // Getters and setters
    /**
     * Get the pet ID.
     * @return the pet ID
     */
    public Long getId() {
        return id;
    }
    /**
     * Set the pet ID.
     * @param id the pet ID
     */
    public void setId(Long id) {
        this.id = id;
    }
    /**
     * Get the pet name.
     * @return the pet name
     */
    public String getName() {
        return name;
    }
    /**
     * Set the pet name.
     * @param name the pet name
     */
    public void setName(String name) {
        this.name = name;
    }
    /**
     * Get the pet species.
     * @return the pet species
     */
    public String getSpecies() {
        return species;
    }
    /**
     * Set the pet species.
     * @param species the pet species
     */
    public void setSpecies(String species) {
        this.species = species;
    }
    /**
     * Get the pet breed.
     * @return the pet breed
     */
    public String getBreed() {
        return breed;
    }
    /**
     * Set the pet breed.
     * @param breed the pet breed
     */
    public void setBreed(String breed) {
        this.breed = breed;
    }
    /**
     * Get the pet age.
     * @return the pet age
     */
    public int getAge() {
        return age;
    }
    /**
     * Set the pet age.
     * @param age the pet age
     */
    public void setAge(int age) {
        this.age = age;
    }
    /**
     * Get the pet gender.
     * @return the pet gender
     */
    public String getGender() {
        return gender;
    }
    /**
     * Set the pet gender.
     * @param gender the pet gender
     */
    public void setGender(String gender) {
        this.gender = gender;
    }
    /**
     * Get the pet price.
     * @return the pet price
     */
    public double getPrice() {
        return price;
    }
    /**
     * Set the pet price.
     * @param price the pet price
     */
    public void setPrice(double price) {
        this.price = price;
    }
    /**
     * Get the pet status.
     * @return the pet status
     */
    public String getStatus() {
        return status;
    }
    /**
     * Set the pet status.
     * @param status the pet status
     */
    public void setStatus(String status) {
        this.status = status;
    }
    /**
     * Get the pet description.
     * @return the pet description
     */
    public String getDescription() {
        return description;
    }
    /**
     * Set the pet description.
     * @param description the pet description
     */
    public void setDescription(String description) {
        this.description = description;
    }
    /**
     * Get the pet image URL.
     * @return the pet image URL
     */
    public String getImageUrl() {
        return imageUrl;
    }
    /**
     * Set the pet image URL.
     * @param imageUrl the pet image URL
     */
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    /**
     * Get the owner of the pet.
     * @return the customer who owns the pet
     */
    public Customer getOwner() {
        return owner;
    }

    /**
     * Set the owner of the pet.
     * @param owner the customer who owns the pet
     */
    public void setOwner(Customer owner) {
        this.owner = owner;
    }
}
