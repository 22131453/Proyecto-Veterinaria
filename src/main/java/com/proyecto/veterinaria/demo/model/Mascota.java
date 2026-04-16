package com.proyecto.veterinaria.demo.model;

import com.proyecto.veterinaria.demo.model.Mascota;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "mascota")
@Data 
@NoArgsConstructor
 @AllArgsConstructor
public class Mascota {
    @jakarta.persistence.Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer mascota_id;
    private String especie;
    private String raza;

    private LocalDate fecha_nacimiento;


    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente; 
}
