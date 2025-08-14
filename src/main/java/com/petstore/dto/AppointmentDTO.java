package com.petstore.dto;

import java.time.LocalDateTime;

import com.petstore.model.Appointment;

public class AppointmentDTO {
    public Long id;
    public Long customerId;
    public Long petId;
    public Long employeeId;
    public String serviceType;
    public LocalDateTime date;
    public String status;

    public AppointmentDTO(Appointment appointment) {
        this.id = appointment.getId();
        this.customerId = appointment.getCustomer() != null ? appointment.getCustomer().getId() : null;
        this.petId = appointment.getPet() != null ? appointment.getPet().getId() : null;
        this.employeeId = appointment.getEmployee() != null ? appointment.getEmployee().getId() : null;
        this.serviceType = appointment.getServiceType();
        this.date = appointment.getDate();
        this.status = appointment.getStatus();
    }
}
