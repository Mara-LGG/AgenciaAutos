package com.mx.AgenciaAutos.controller;

import org.springframework.web.bind.annotation.RestController;

import com.mx.AgenciaAutos.entity.Marcas;
import com.mx.AgenciaAutos.service.MarcaServImp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping(path = "marcasws")
@CrossOrigin
public class MarcaWs {

	@Autowired
	private MarcaServImp marcaServImp;
	
	// http://localhost:9000/marcasws/mostrar
	@GetMapping(path = "mostrar")
	public List<Marcas> mostrar(){
		return marcaServImp.mostrar();
	} // mostrar
	
	// http://localhost:9000/marcasws/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Marcas marca){
		try {
			boolean response = marcaServImp.guardar(marca);
			if(response == false)
				return new ResponseEntity<String>("No se guardo, ya existe el id o el nombre", HttpStatus.OK);
			else
				return new ResponseEntity<Marcas>(marca, HttpStatus.CREATED);
					
		} catch (Exception e) {
			return new ResponseEntity<String>("Error al gurdar" + e.getMessage(), HttpStatus.OK);
		} // try catch
	} // guardar
	
	// http://localhost:9000/marcasws/buscar
	@PostMapping(path = "buscar")
	public ResponseEntity<?>buscar(@RequestBody Marcas marca){
		
		Marcas marcaEncontrada = marcaServImp.buscar(marca.getIdMarca());
		
		if(marcaEncontrada == null)
			return new ResponseEntity<String>("No se encontro ese registro", HttpStatus.OK);
		else 
			return new ResponseEntity<Marcas>(marcaEncontrada, HttpStatus.CREATED);
	}// buscar
	
	// http://localhost:9000/marcasws/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?>editar(@RequestBody Marcas marca){
		try {
			boolean response = marcaServImp.editar(marca);
			
			if(response == false)
				return new ResponseEntity<String>("No existe ese registro para editar", HttpStatus.OK);
			else 
				return new ResponseEntity<Marcas>(marca, HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<String>("Error al editar" + e.getMessage(), HttpStatus.OK);
		} // try carch
	} // editar
	
	// http://localhost:9000/marcasws/eliminar/{idMarca}
	@DeleteMapping(path = "eliminar/{idMarca}")
	
	public ResponseEntity<?> eliminar(@PathVariable("idMarca")Integer idMarca){
		try {
			boolean response = marcaServImp.eliminar(idMarca);
			if(response == false)
				return new ResponseEntity<String>("No existe ese registro para eliminar", HttpStatus.OK);
			else
				return new ResponseEntity<String>("Eliminado correctamente", HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>("Error al eliminar", HttpStatus.OK);
		} // try cartch
	} // eliminar
	
}// class MarcaWs
