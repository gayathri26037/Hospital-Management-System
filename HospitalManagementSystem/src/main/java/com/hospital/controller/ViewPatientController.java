package com.hospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.hospital.service.PatientService;

@Controller
public class ViewPatientController {

    @Autowired
    private PatientService service;

    @GetMapping("/view")
    public String viewPatients(Model model) {
        model.addAttribute("patients", service.getAllPatients());
        return "view_patients";
    }
}