package com.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.hospital.model.Patient;
import com.hospital.service.PatientService;

@Controller
public class AddPatientController {

    @Autowired
    private PatientService service;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "add_patient";
    }

    @PostMapping("/save")
    public String savePatient(@ModelAttribute Patient patient) {
        service.savePatient(patient);
        return "redirect:/view";
    }
}