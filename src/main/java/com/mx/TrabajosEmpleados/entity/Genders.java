package com.mx.TrabajosEmpleados.entity;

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
@Table(name = "GENDERS")
@Data
public class Genders {

	@Id
	@Column(name ="ID")
	private Integer idGenero;
	
	@Column(name = "NAME")
	private String nombreGenero;
	
	
	// Cardinalidad o relacion
	// Un genero le puede pertenecer a muchos emploeados
	@OneToMany (mappedBy = "genero", cascade = CascadeType.ALL)
	@JsonIgnore     // Omitir una propiedad o lista de propiedades
	private List<Employees> lista = new ArrayList<>();
}
