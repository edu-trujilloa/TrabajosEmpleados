package com.mx.TrabajosEmpleados.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "EMPLOYEES")
@Data
public class Employees {

	@Id
	@Column (name ="ID")
	private Integer idEmpleado;
		
	@Column (name="NAME")
	private String nombreEmpleado;
	
	@Column (name ="LAST_NAME")
	private String appEmpleado;
	
	@Column (name ="BIRTHDATE")
	private Date fechaNacEmpleado;
	
	// Cardinalidad o relacion
	// Muchos empleados tienen un genero y un trabajo
	
	// FetchType indica que la relacion va a ser cargada al momento
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "GENDER_ID")
	private Genders genero;		// Esta variable debe ser igual al mappedBy = "genero"
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "JOB_ID")
	private Jobs trabajo;		// Esta variable debe ser igual al mappedBy = "trabajo"
	
	// Cardinalidad o relacion
	// Un empleado puede tener muchas horas trabajadas
	@OneToMany (mappedBy = "empleado", cascade = CascadeType.ALL)
	@JsonIgnore     // Omitir una propiedad o lista de propiedades
	private List<EmployeeWorkedHours> lista = new ArrayList<>();
	
}
