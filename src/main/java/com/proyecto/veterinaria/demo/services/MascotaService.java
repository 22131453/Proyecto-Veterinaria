package com.proyecto.veterinaria.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.veterinaria.demo.model.Mascota;
import com.proyecto.veterinaria.demo.repository.MascotaRepository;

    
@Service
public class MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    public List<Mascota> listarTodas() {
        return mascotaRepository.findAll();
    }

    public Mascota buscarPorId(Integer id) {
        return mascotaRepository.findById(id).orElse(null);
    }

    public Mascota guardar(Mascota mascota) {
        // Aquí podrías validar, por ejemplo, que la especie no sea nula
        return mascotaRepository.save(mascota);
    }

    public void eliminar(Integer id) {
        mascotaRepository.deleteById(id);
    }
}
    

