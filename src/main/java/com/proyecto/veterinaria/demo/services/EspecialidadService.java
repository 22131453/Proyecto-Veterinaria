package com.proyecto.veterinaria.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.veterinaria.demo.model.Especialidad;
import com.proyecto.veterinaria.demo.repository.EspecialidadRepository;

import java.util.List;

@Service
public class EspecialidadService {
    @Autowired
    private EspecialidadRepository repository;

    public List<Especialidad> listarTodas() {
        return repository.findAll();
    }

    public Especialidad guardar(Especialidad especialidad) {
        return repository.save(especialidad);
        }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
