package com.pm.patientservice.mapper;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.model.Patient;

import java.time.LocalDate;

public class PatientMapper
{
    public static PatientResponseDTO toDTO(Patient patient)
    {
        PatientResponseDTO patientDTO = new PatientResponseDTO();
        patientDTO.setAddress(patient.getAddress());
        patientDTO.setDateOfBirth(String.valueOf(patient.getDateOfBirth()));
        patientDTO.setEmail(patient.getEmail());
        patientDTO.setId(String.valueOf(patient.getId()));
        patientDTO.setName(patient.getName());

        return patientDTO;
    }

    public static Patient toPatient(PatientRequestDTO patientRequestDTO)
    {
        Patient patient = new Patient();
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setName(patientRequestDTO.getName());
        patient.setRegistrationDate(LocalDate.parse(patientRequestDTO.getRegistrationDate()));
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));

        return patient;
    }
}
