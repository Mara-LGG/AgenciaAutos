package com.mx.AgenciaAutos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.AgenciaAutos.entity.Marcas;
import com.mx.AgenciaAutos.repository.MarcasRepository;

@Service
public class MarcaServImp implements MarcaServ{
	
	@Autowired
	private MarcasRepository marcasRepository;

	@Transactional(readOnly = true)
	@Override
	public List<Marcas> mostrar() {
		
		return marcasRepository.findAll();
	} // mostrar

	@Transactional
	@Override
	public boolean guardar(Marcas marca) {
	    if (marca == null || marca.getNombre() == null || marca.getNombre().isBlank()) {
	        return false;
	    } // if

	    for (Marcas m : mostrar()) {
	        boolean mismoId = m.getIdMarca() == marca.getIdMarca();
	        boolean mismoNombre = m.getNombre() != null &&
	                m.getNombre().equalsIgnoreCase(marca.getNombre());

	        
	        if (mismoId || mismoNombre) {
	            return false;
	        } // id
	    } // for

	    marcasRepository.save(marca);
	    return true;
	} // guardar 

	@Transactional(readOnly = true)
	@Override
	public Marcas buscar(Integer idMarca) {
		
		return marcasRepository.findById(idMarca).orElse(null);
	} // buscar

	@Transactional
	@Override
	public boolean editar(Marcas marca) {
		
		if(buscar(marca.getIdMarca()) != null) {
			marcasRepository.save(marca);
			return true;
		}else 
		return false;
	} // editar

	@Transactional
	@Override
	public boolean eliminar(Integer idMarca) {
		if(buscar(idMarca)!=null) {
			marcasRepository.deleteById(idMarca);
			return true;
		} // id
		return false;
	}// eliminar

	
	
} // class MarcaServImp
