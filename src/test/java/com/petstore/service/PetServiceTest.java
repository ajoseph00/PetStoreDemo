package com.petstore.service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import com.petstore.model.Pet;
import com.petstore.repository.PetRepository;

class PetServiceTest {
    @Mock
    private PetRepository petRepository;

    @InjectMocks
    private PetService petService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllPets_returnsList() {
        Pet pet = new Pet();
        pet.setId(1L);
        when(petRepository.findAll()).thenReturn(Arrays.asList(pet));
        List<Pet> pets = petService.getAllPets();
        assertEquals(1, pets.size());
        assertEquals(1L, pets.get(0).getId());
    }

    @Test
    void getPetById_found() {
        Pet pet = new Pet();
        pet.setId(2L);
        when(petRepository.findById(2L)).thenReturn(Optional.of(pet));
        Optional<Pet> result = petService.getPetById(2L);
        assertTrue(result.isPresent());
        assertEquals(2L, result.get().getId());
    }

    @Test
    void getPetById_notFound() {
        when(petRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Pet> result = petService.getPetById(99L);
        assertFalse(result.isPresent());
    }

    @Test
    void savePet_savesAndReturns() {
        Pet pet = new Pet();
        pet.setName("Fluffy");
        when(petRepository.save(pet)).thenReturn(pet);
        Pet saved = petService.savePet(pet);
        assertEquals("Fluffy", saved.getName());
    }

    @Test
    void deletePet_deletesById() {
        doNothing().when(petRepository).deleteById(5L);
        petService.deletePet(5L);
        verify(petRepository, times(1)).deleteById(5L);
    }

    @Test
    void savePet_nullPet_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> petService.savePet(null));
    }
}
