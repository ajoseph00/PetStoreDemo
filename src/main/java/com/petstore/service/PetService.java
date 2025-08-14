package com.petstore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petstore.model.Pet;
import com.petstore.repository.PetRepository;

@Service
public class PetService {
    @Autowired
    private PetRepository petRepository;

    /**
     * Retrieve all pets.
     * @return list of all pets
     */
    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    /**
     * Retrieve a pet by ID.
     * @param id the pet ID
     * @return the pet if found, or empty if not
     */
    public Optional<Pet> getPetById(Long id) {
        return petRepository.findById(id);
    }

    /**
     * Save or update a pet.
     * @param pet the pet to save
     * @return the saved pet
     */
    public Pet savePet(Pet pet) {
        if (pet == null) {
            throw new IllegalArgumentException("Pet must not be null");
        }
        return petRepository.save(pet);
    }

    /**
     * Delete a pet by ID.
     * @param id the pet ID
     */
    public void deletePet(Long id) {
        petRepository.deleteById(id);
    }
}
