package com.proyecto.veterinaria.demo.repository;
import com.proyecto.veterinaria.demo.model.HistorialClinico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface HistorialClinicoRepository extends JpaRepository<HistorialClinico, Integer> {

}
    

