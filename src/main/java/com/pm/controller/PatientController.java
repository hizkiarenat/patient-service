package com.pm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pm.dto.PatientResponseDTO;
import com.pm.service.PatientService;

@RestController
@RequestMapping("/api/v1")
public class PatientController {

    @Autowired
    PatientService patientService;

    @GetMapping("/patient")
    public ResponseEntity<List<PatientResponseDTO>> getAllPatient () {
    List<PatientResponseDTO> patientResponseDTO =  patientService.getPatient();
        return ResponseEntity.ok(patientResponseDTO);
}
}
