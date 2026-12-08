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
@Table(name = "JOBS")
@Data
public class Jobs {

	@Id
	@Column (name = "ID")
	private Integer idTrabajo;
	
	@Column (name = "NAME")
	private String nombreTrabajo;
	
	@Column (name = "SALARY")
	private Float salario;
	
	// Cardinalidad o relacion
	// Un trabajo puede tener muchos empleados
	@OneToMany (mappedBy = "trabajo", cascade = CascadeType.ALL)
	@JsonIgnore     // Omitir una propiedad o lista de propiedades
	private List<Employees> lista = new ArrayList<>();
}
