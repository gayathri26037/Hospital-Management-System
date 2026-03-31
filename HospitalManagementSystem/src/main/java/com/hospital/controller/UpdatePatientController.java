package com.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.hospital.model.Patient;
import com.hospital.service.PatientService;

@Controller
public class UpdatePatientController {

    @Autowired
    private PatientService service;

    @GetMapping("/edit/{id}")
    public String editPatient(@PathVariable int id, Model model) {
        model.addAttribute("patient", service.getPatientById(id));
        return "update_patient";
    }

    @PostMapping("/update")
    public String updatePatient(@ModelAttribute Patient patient) {
        service.savePatient(patient);
        return "redirect:/view";
    }
}