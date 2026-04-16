package com.proyecto.veterinaria.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.proyecto.veterinaria.demo.model.Mascota;

public interface MascotaRepository  extends JpaRepository<Mascota, Integer> {

}