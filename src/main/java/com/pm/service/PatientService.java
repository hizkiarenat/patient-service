package com.pm.service;

import java.util.List;

import com.pm.dto.PatientResponseDTO;

public interface PatientService {

    public List<PatientResponseDTO> getPatient();
    
}
