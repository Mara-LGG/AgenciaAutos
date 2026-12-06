package com.mx.AgenciaAutos.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="MARCA")
@Data
public class Marcas {
	
	@Id
	@Column(name="ID_MARCA")
	private Integer IdMarca;
	
	@Column(name="NOMBRE")
	private String nombre;
	
	@Column(name="DESCRIPCION")
	private String descropcion;
	
	@OneToMany(mappedBy = "marca", cascade = CascadeType.ALL)
	@JsonIgnore // Omite una propiedad o lista de propiedades
	private List<Modelos> lista = new ArrayList<>();

}// class Marcas
