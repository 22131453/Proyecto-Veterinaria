package com.proyecto.veterinaria.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.veterinaria.demo.model.Veterinario;
import com.proyecto.veterinaria.demo.services.VeterinarioService;

@RestController
@RequestMapping ("/api/veterinarios")
public class VeterinarioController {
    @Autowired private VeterinarioService service;
    @GetMapping public List<Veterinario> get() { return service.listar(); }
}

    

