package com.petstore.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petstore.dto.AppointmentDTO;
import com.petstore.model.Appointment;
import com.petstore.service.AppointmentService;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    @Autowired
    private AppointmentService appointmentService;

    /**
     * Book a new vet appointment for a pet.
     * @param appointment the appointment to create
     * @return the created appointment DTO
     */
    @PostMapping
    public AppointmentDTO bookAppointment(@RequestBody Appointment appointment) {
        Appointment saved = appointmentService.saveAppointment(appointment);
        return new AppointmentDTO(saved);
    }

    /**
     * Get all appointments.
     * @return list of all appointment DTOs
     */
    @GetMapping
    public List<AppointmentDTO> getAllAppointments() {
        return appointmentService.getAllAppointments().stream().map(AppointmentDTO::new).collect(Collectors.toList());
    }

    /**
     * Get an appointment by ID.
     * @param id the appointment ID
     * @return the appointment DTO if found, or 404 if not
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getAppointmentById(@PathVariable Long id) {
        Optional<Appointment> appointment = appointmentService.getAppointmentById(id);
        if (appointment.isPresent()) {
            return ResponseEntity.ok(new AppointmentDTO(appointment.get()));
        } else {
            return ResponseEntity.status(404).body("Sorry, an appointment with that ID does not exist in the database.");
        }
    }

    /**
     * Delete an appointment by ID.
     * @param id the appointment ID
     * @return 204 No Content if deleted
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }
}
