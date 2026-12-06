package com.mx.AgenciaAutos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.AgenciaAutos.entity.Marcas;
import com.mx.AgenciaAutos.entity.Modelos;
import com.mx.AgenciaAutos.repository.MarcasRepository;
import com.mx.AgenciaAutos.repository.ModelosRepository;

@Service
public class ModelosServImp {

	@Autowired
	private ModelosRepository modelosRepository;
	
	@Autowired
	private MarcasRepository marcasRepository;
	
	@Transactional(readOnly = true)
	public List<Modelos> mostrar(){
		// Polimorfismo puro o casteo cambiar un tipo de dato por otro
		return (List<Modelos>) modelosRepository.findAll();
	}// mostrar
	
	@Transactional
	public String guardar(Modelos modelo) {
		
		String respuesta = "";
		boolean banderaMarca = false;
		boolean banderaModelo = false;
		
		for(Marcas ma : marcasRepository.findAll()){
		if(ma.getIdMarca().equals(modelo.getMarca().getIdMarca())) {
			banderaMarca = true;
			
			for(Modelos mo : mostrar()) {
				if(mo.getIdModelos().equals(modelo.getIdModelos())) {
					respuesta = "idModeloExiste";
					banderaModelo = true;
					break;
				}else if (mo.getNombre().equals(modelo.getNombre())) {
					respuesta = "nombreModeExiste";
					banderaModelo = true;
					break;
				}
			}
			break;
		}
	}
		if(banderaMarca == false) {
			respuesta = "idMarcaNoExiste";
			banderaModelo = true;
		}else if(banderaModelo = false)
				modelosRepository.save(modelo);
		return respuesta;
	} // guardar
	
} // class ModelosServImp
