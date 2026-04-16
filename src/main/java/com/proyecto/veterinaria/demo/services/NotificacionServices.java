package com.proyecto.veterinaria.demo.services;

import com.proyecto.veterinaria.demo.model.Notificacion;
import com.proyecto.veterinaria.demo.repository.NotificacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificacionServices {

	@Autowired
	private NotificacionRepository repository;
	
	public List<Notificacion> listarTodas() {
		return repository.findAll();
	}
	
	public Notificacion guardar(Notificacion notificacion) {
		return repository.save(notificacion);
	}
	
}
