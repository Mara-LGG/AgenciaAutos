package com.mx.AgenciaAutos.service;

import java.util.List;

import com.mx.AgenciaAutos.entity.Marcas;

public interface MarcaServ {

	public List<Marcas> mostrar();
	
	public boolean guardar(Marcas marca);
	
	public Marcas buscar(Integer idMarca);
	
	public boolean editar(Marcas marca);
	
	public boolean eliminar(Integer idMarca);
	
} // interface MarcaServ
