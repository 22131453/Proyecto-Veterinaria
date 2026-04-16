package com.proyecto.veterinaria.demo.controller;

import com.proyecto.veterinaria.demo.model.HistorialClinico;
import com.proyecto.veterinaria.demo.services.HistorialClinicoServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/historiales")
@CrossOrigin(origins = "*")
public class HistorialClinicoController {

    @Autowired
    private HistorialClinicoServices historialServices;

    @GetMapping
    public ResponseEntity<List<HistorialClinico>> listar() {
        return ResponseEntity.ok(historialServices.listarTodos());
    }

    @PostMapping
    public ResponseEntity<HistorialClinico> crear(@RequestBody HistorialClinico historial) {
        return ResponseEntity.status(HttpStatus.CREATED).body(historialServices.guardar(historial));
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistorialClinico> obtener(@PathVariable Integer id) {
        return historialServices.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistorialClinico> actualizar(@PathVariable Integer id, @RequestBody HistorialClinico historial) {
        return historialServices.buscarPorId(id)
                .map(h -> {
                   return ResponseEntity.ok(historialServices.guardar(historial));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        try {
            historialServices.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

    

