package com.proyecto.veterinaria.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.veterinaria.demo.model.Mascota;
import com.proyecto.veterinaria.demo.services.MascotaService;
@RestController
@RequestMapping("/api/mascotas")
@CrossOrigin(origins = "*")
public class MascotaController {
    @Autowired
    private MascotaService mascotaService;

    @GetMapping
    public List<Mascota> obtenerMascotas() {
        return mascotaService.listarTodas();
    }
    @GetMapping("/{id}")
    
    public Mascota obtenerMascotaPorId(@PathVariable Integer id) {
        return mascotaService.buscarPorId(id);
    }
}
