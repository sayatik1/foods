package com.example.springJPA.controller;


import com.example.springJPA.repository.ManufacturerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ManufacturerController {

    private ManufacturerRepository manufacturerRepository;

    public ManufacturerController(ManufacturerRepository manufacturerRepository){
        this.manufacturerRepository = manufacturerRepository;
    }


}
