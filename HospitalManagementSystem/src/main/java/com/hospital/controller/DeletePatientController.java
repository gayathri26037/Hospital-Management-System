package com.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.hospital.service.PatientService;

@Controller
public class DeletePatientController {

    @Autowired
    private PatientService service;

    @GetMapping("/delete/{id}")
    public String deletePatient(@PathVariable int id) {
        service.deletePatient(id);
        return "redirect:/view";
    }
}