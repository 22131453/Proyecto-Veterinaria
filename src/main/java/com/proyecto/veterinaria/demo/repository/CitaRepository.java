package com.proyecto.veterinaria.demo.repository;

import com.proyecto.veterinaria.demo.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Integer> {
}