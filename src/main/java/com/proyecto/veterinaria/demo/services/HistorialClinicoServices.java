package com.proyecto.veterinaria.demo.services;

import com.proyecto.veterinaria.demo.model.HistorialClinico;
import com.proyecto.veterinaria.demo.repository.HistorialClinicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class HistorialClinicoServices {

    @Autowired
    private HistorialClinicoRepository historialRepository;

    @Transactional(readOnly = true)
    public List<HistorialClinico> listarTodos() {
        return historialRepository.findAll();
    }

    @Transactional
    public HistorialClinico guardar(HistorialClinico historial) {
        return historialRepository.save(historial);
    }

    @Transactional(readOnly = true)
    public Optional<HistorialClinico> buscarPorId(Integer id) {
        return historialRepository.findById(id);
    }

    @Transactional
    public void eliminar(Integer id) {
        if (historialRepository.existsById(id)) {
            historialRepository.deleteById(id);
        } else {
            throw new RuntimeException("Historial no encontrado con id: " + id);
        }
    }
}

    

