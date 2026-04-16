package com.proyecto.veterinaria.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.veterinaria.demo.model.Veterinario;
import com.proyecto.veterinaria.demo.repository.VeterinarioRepository;

@Service
public class VeterinarioService {
    @Autowired private VeterinarioRepository repo;
    public List<Veterinario> listar() { return repo.findAll(); }
    public Veterinario guardar(Veterinario v) { return repo.save(v); }
}
