package com.proyecto.veterinaria.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.proyecto.veterinaria.demo.model.Veterinario;

public interface VeterinarioRepository extends JpaRepository<Veterinario, Integer> {
	
}
