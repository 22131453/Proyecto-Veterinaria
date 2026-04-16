package com.proyecto.veterinaria.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.veterinaria.demo.model.Notificacion;
import com.proyecto.veterinaria.demo.services.NotificacionServices;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {
    @Autowired
    private NotificacionServices service;

    @GetMapping
    public List<Notificacion> getAll() { return service.listarTodas(); }

    @PostMapping
    public Notificacion create(@RequestBody Notificacion n) { return service.guardar(n); }
}
