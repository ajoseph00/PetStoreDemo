package com.petstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.petstore.model.Pet;

/**
 * Repository interface for Pet entity.
 */
@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {
}
