package com.pm.patientservice.service;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.mapper.PatientMapper;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService
{
    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository)
    {
        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDTO> getPatients()
    {
        List<Patient> patients = patientRepository.findAll();

        return patients.stream().map(PatientMapper::toDTO).toList();

    }

    public PatientResponseDTO savePatient(PatientRequestDTO patientRequestDTO)
    {
        Patient patient = patientRepository.save(PatientMapper.toPatient(patientRequestDTO));

        return PatientMapper.toDTO(patient);
    }

    public PatientResponseDTO updatePatient(UUID patientId, PatientRequestDTO patientRequestDTO)
    {
       Patient patient = patientRepository.findById(patientId).orElse(null);

       patient.setName(patientRequestDTO.getName());
       patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
       patient.setEmail(patientRequestDTO.getEmail());
       patient.setAddress(patientRequestDTO.getAddress());
       patientRepository.save(patient);

       return PatientMapper.toDTO(patient);
    }

    public void deletePatient(UUID patientId)
    {
        patientRepository.deleteById(patientId);
    }
}
