package com.mx.AgenciaAutos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="MODELOS")
@Data
public class Modelos {
	
	@Id 
	@Column(name="ID_MODELOS")
	private Integer idModelos;
	
	@Column(name="NOMBRE")
	private String nombre;
	
	@Column(name="PRECIO")
	private Double precio;
	
	// FetchType indica que la relación va a ser cargada en el momento 
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="FK_MARCA")
	private Marcas marca; // esta variable debe de ser igual a la que pusiste en el mappedBy

}
