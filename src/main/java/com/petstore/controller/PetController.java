package com.petstore.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.petstore.dto.PetDTO;
import com.petstore.model.Pet;
import com.petstore.service.PetService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/pets")
@Tag(name = "Pet", description = "Operations related to pets in the store")
public class PetController {
    @Autowired
    private PetService petService;


    /**
     * Retrieve all pets.
     * @return list of all pets as DTOs
     */
    @Operation(summary = "Get all pets", description = "Retrieve a list of all pets in the store.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "List of pets returned successfully")
    })
    @GetMapping
    public List<PetDTO> getAllPets() {
        return petService.getAllPets().stream()
            .map(PetDTO::new)
            .collect(Collectors.toList());
    }


    /**
     * Retrieve a pet by ID.
     * @param id the pet ID
     * @return the pet DTO if found, or a 404 message if not
     */
    @Operation(summary = "Get pet by ID", description = "Retrieve a pet by its unique ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Pet found and returned"),
        @ApiResponse(responseCode = "404", description = "Pet not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<?> getPetById(
            @Parameter(description = "ID of the pet to retrieve", required = true)
            @PathVariable Long id) {
        Optional<Pet> pet = petService.getPetById(id);
        if (pet.isPresent()) {
            return ResponseEntity.ok(new PetDTO(pet.get()));
        } else {
            return ResponseEntity.status(404)
                .body("Sorry, a pet with that ID does not exist in the database.");
        }
    }



    /**
     * Handle not found and invalid request exceptions.
     * @param ex the exception
     * @return a friendly error message
     */
    @ExceptionHandler
    @ResponseBody
    @ResponseStatus(org.springframework.http.HttpStatus.NOT_FOUND)
    public String handleNotFoundException(Exception ex) {
        if (ex instanceof org.springframework.http.converter.HttpMessageNotReadableException) {
            return "Invalid request.";
        }
        return "Sorry, a pet with that ID does not exist in the database.";
    }


    /**
     * Create a new pet.
     * @param pet the pet to create
     * @return the created pet DTO
     */
    @Operation(summary = "Create a new pet", description = "Add a new pet to the store.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Pet created successfully")
    })
    @PostMapping
    public PetDTO createPet(
            @Parameter(description = "Pet object to be created", required = true)
            @RequestBody Pet pet) {
        return new PetDTO(petService.savePet(pet));
    }


    /**
     * Delete a pet by ID.
     * @param id the pet ID
     * @return 204 No Content if deleted
     */
    @Operation(summary = "Delete a pet", description = "Delete a pet by its unique ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Pet deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Pet not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(
            @Parameter(description = "ID of the pet to delete", required = true)
            @PathVariable Long id) {
        petService.deletePet(id);
        return ResponseEntity.noContent().build();
    }
}
