package com.mx.TrabajosEmpleados.service;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.TrabajosEmpleados.entity.Employees;
import com.mx.TrabajosEmpleados.entity.Jobs;
import com.mx.TrabajosEmpleados.repository.EmployeesRepository;
import com.mx.TrabajosEmpleados.repository.JobsRepository;

@Service
public class EmployeeServImp {

	@Autowired
	private EmployeesRepository employeesRepository;
	
	@Autowired
	private JobsRepository jobsRepository;
	
	@Transactional(readOnly=true)
	public List<Employees> mostrar(){
		//Polimorfismo. Cambiar un tipo de dato a otro tipo
		// Se esta cambiando un Iterable a una lista.
		return (List<Employees>) employeesRepository.findAll();
	}
	
	@Transactional
	public String guardar (Employees empleado) {
		boolean banderaNombre = false;
		boolean banderaApp = false;
		boolean banderaEdad = false;
		boolean banderaIdEmpleado = false;
		boolean banderaTrabajo = false;
		boolean banderaGenero = false;
		String msg = "Guardado";
		LocalDate fechaNac = empleado.getFechaNacEmpleado().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();;
	    // true si nació hoy hace 18 años o antes
        banderaEdad= (fechaNac != null) && !fechaNac.isAfter(LocalDate.now().minusYears(18));
        
        if(!banderaEdad) {
        	msg = "El empleado no es mayor de edad";
        }
	    
		for (Jobs j : jobsRepository.findAll()){
			if(j.getIdTrabajo().equals(empleado.getTrabajo().getIdTrabajo())) {
					// El traabajo existe
					banderaTrabajo = true;	
				for (Employees emp : employeesRepository.findAll()) {	
					if(empleado.getGenero().getIdGenero() >2) {
						banderaGenero = true;
						msg = "Error de genero";
						break;
					}
					if (emp.getIdEmpleado().equals(empleado.getIdEmpleado())) {
						//El id del Empleado ya existe
						banderaIdEmpleado = true; 
						msg = "idEmpleado repetido";
						break;
					}else if(emp.getNombreEmpleado().toUpperCase()
							.equals(empleado.getNombreEmpleado().toUpperCase())) {
						//El nombre ya existe
						banderaNombre = true;
						msg = "Este nombre de empleado ya existe";
						break;
					}else if(emp.getAppEmpleado().toUpperCase()
							.equals(empleado.getAppEmpleado().toUpperCase())) {
						// El apellido ya existe
						banderaApp = true;
						msg = "Este Apellido de empleado ya existe";
						break;
					}
				}
				break;
			}
		}
		if(banderaTrabajo == false) {
			msg = "No existe el trabajo ingresado";
			banderaNombre = true;
			banderaApp = true;
			banderaIdEmpleado  = true;
		}else if (!banderaNombre && !banderaApp && !banderaIdEmpleado && banderaEdad && !banderaGenero) {
				employeesRepository.save(empleado);	
		}
		return msg;
	}

	
	@Transactional(readOnly = true)
	public List<Employees>buscarXtrabajo(String job){
		List<Employees> nombres = new ArrayList<>();
		for (Employees emp : mostrar()) {
			if(emp.getTrabajo().getNombreTrabajo().toUpperCase().equals(job.toUpperCase())) {
				nombres.add(emp);
			}
		}
		return nombres;
	}

	
}
