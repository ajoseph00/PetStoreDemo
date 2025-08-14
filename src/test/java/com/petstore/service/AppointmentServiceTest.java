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

import com.petstore.model.Appointment;
import com.petstore.repository.AppointmentRepository;

class AppointmentServiceTest {
    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private AppointmentService appointmentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllAppointments_returnsList() {
        Appointment appt = new Appointment();
        appt.setId(1L);
        when(appointmentRepository.findAll()).thenReturn(Arrays.asList(appt));
        List<Appointment> appts = appointmentService.getAllAppointments();
        assertEquals(1, appts.size());
        assertEquals(1L, appts.get(0).getId());
    }

    @Test
    void getAppointmentById_found() {
        Appointment appt = new Appointment();
        appt.setId(2L);
        when(appointmentRepository.findById(2L)).thenReturn(Optional.of(appt));
        Optional<Appointment> result = appointmentService.getAppointmentById(2L);
        assertTrue(result.isPresent());
        assertEquals(2L, result.get().getId());
    }

    @Test
    void getAppointmentById_notFound() {
        when(appointmentRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Appointment> result = appointmentService.getAppointmentById(99L);
        assertFalse(result.isPresent());
    }

    @Test
    void saveAppointment_savesAndReturns() {
        Appointment appt = new Appointment();
        when(appointmentRepository.save(appt)).thenReturn(appt);
        Appointment saved = appointmentService.saveAppointment(appt);
        assertEquals(appt, saved);
    }

    @Test
    void deleteAppointment_deletesById() {
        doNothing().when(appointmentRepository).deleteById(5L);
        appointmentService.deleteAppointment(5L);
        verify(appointmentRepository, times(1)).deleteById(5L);
    }

    @Test
    void saveAppointment_null_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> appointmentService.saveAppointment(null));
    }
}
