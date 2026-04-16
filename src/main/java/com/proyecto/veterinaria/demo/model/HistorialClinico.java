package com.proyecto.veterinaria.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;


public class HistorialClinico {
   @Entity
@Table(name = "historial_clinico")
@Data 
@NoArgsConstructor
 @AllArgsConstructor
public class HistorialClinico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer historial_id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;

    private String motivo_consulta;
    private String sintomas;
    private String diagnostico;
    private String tratamiento;
    private String observaciones;

    @ManyToOne
    @JoinColumn(name = "mascota_id")
    private Mascota mascota;

    @ManyToOne
    @JoinColumn(name = "veterinario_id")
    private Veterinario veterinario;

    @ManyToOne
    @JoinColumn(name = "cita_id")
    private Cita cita;
}


}