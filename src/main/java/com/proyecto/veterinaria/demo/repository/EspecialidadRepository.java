package com.proyecto.veterinaria.demo.repository;

import com.proyecto.veterinaria.demo.model.Especialidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EspecialidadRepository extends JpaRepository<Especialidad, Integer> {
	
}
