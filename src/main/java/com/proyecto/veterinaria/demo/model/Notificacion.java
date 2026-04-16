package com.proyecto.veterinaria.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notificacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer notificacion_id;
    private String mensaje;
    private String tipo;
    private String fecha_envio;
    private String estado;
    private String contenido;
    private Integer cliente_id;
    private Integer cita_id;
}
