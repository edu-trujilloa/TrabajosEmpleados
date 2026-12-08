package com.mx.TrabajosEmpleados.entity;

import java.util.Date;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table (name = "EMPLOYEE_WORKED_HOURS")
@Data
public class EmployeeWorkedHours {
	@Id
	@Column (name ="ID")
	private Integer idHorasTrabajo;
		
	@Column (name = "WORKED_HOURS")
	private Float horasTrabajadas;
	
	@Column (name = "WORKED_DATE")
	private Date fechaTrabajo;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "EMPLOYEE_ID")
	private Employees empleado;		// Esta variable debe ser igual al mappedBy = "empleado"

}
