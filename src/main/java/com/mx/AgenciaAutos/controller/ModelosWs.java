package com.mx.AgenciaAutos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.AgenciaAutos.entity.Modelos;
import com.mx.AgenciaAutos.service.ModelosServImp;

@RestController
@RequestMapping(path = "modelosws")
@CrossOrigin
public class ModelosWs {
	
	@Autowired
	private ModelosServImp modelosServImp;
	
	// http://localhost:9000/modelosws/mostrar
	@GetMapping(path = "mostrar")
	public List<Modelos> mostrar(){
		return modelosServImp.mostrar();
	}// mostrar
	
	// http://localhost:9000/modelosws/guardar
	@PostMapping(path = "gusrdar")
	public ResponseEntity<?>guardar(){
		return null;
	}
	
}
