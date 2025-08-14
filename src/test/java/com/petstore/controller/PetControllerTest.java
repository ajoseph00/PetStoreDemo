package com.petstore.controller;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.petstore.model.Pet;
import com.petstore.service.PetService;

@WebMvcTest(PetController.class)
public class PetControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PetService petService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllPets() throws Exception {
        Pet pet = new Pet();
        pet.setId(1L);
        pet.setName("Buddy");
        Mockito.when(petService.getAllPets()).thenReturn(Arrays.asList(pet));

        mockMvc.perform(get("/pets"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Buddy"));
    }

    @Test
    void testGetPetById() throws Exception {
        Pet pet = new Pet();
        pet.setId(1L);
        pet.setName("Buddy");
        Mockito.when(petService.getPetById(1L)).thenReturn(Optional.of(pet));

        mockMvc.perform(get("/pets/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Buddy"));
    }

    @Test
    void testCreatePet() throws Exception {
        Pet pet = new Pet();
        pet.setName("Buddy");
        Mockito.when(petService.savePet(Mockito.any(Pet.class))).thenReturn(pet);

        mockMvc.perform(post("/pets")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(pet)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Buddy"));
    }

    @Test
    void testDeletePet() throws Exception {
        Mockito.doNothing().when(petService).deletePet(1L);
        mockMvc.perform(delete("/pets/1"))
                .andExpect(status().isNoContent());
    }
}
