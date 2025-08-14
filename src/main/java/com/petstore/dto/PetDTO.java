package com.petstore.dto;

import com.petstore.model.Pet;

/**
 * Data Transfer Object for Pet.
 */
public class PetDTO {
    public Long id;
    public String name;
    public String species;
    public String breed;
    public int age;
    public String gender;
    public double price;
    public String status;
    public String description;
    public String imageUrl;

    public PetDTO(Pet pet) {
        this.id = pet.getId();
        this.name = pet.getName();
        this.species = pet.getSpecies();
        this.breed = pet.getBreed();
        this.age = pet.getAge();
        this.gender = pet.getGender();
        this.price = pet.getPrice();
        this.status = pet.getStatus();
        this.description = pet.getDescription();
        this.imageUrl = pet.getImageUrl();
    }
}