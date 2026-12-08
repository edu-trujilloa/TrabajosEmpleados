package com.mx.TrabajosEmpleados.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.TrabajosEmpleados.entity.Jobs;
import com.mx.TrabajosEmpleados.repository.JobsRepository;

@Service
public class JobsServImp {

	@Autowired
	private JobsRepository jobsRepository;
	
	@Transactional(readOnly=true)
	public List<Jobs> mostrar(){
		//Polimorfismo. Cambiar un tipo de dato a otro tipo
		// Se esta cambiando un Iterable a una lista.
		return (List<Jobs>) jobsRepository.findAll();
	}
		
	
	@Transactional 
	public String guardar(Jobs jobs){
		boolean banderaId = false;
		boolean nombreTrabajo = false;
		boolean salario = false;
		String msg = "Guardado";
		
		for (Jobs j : jobsRepository.findAll()) {
			if(jobs.getIdTrabajo() == j.getIdTrabajo()) {
				// El idTrabajo ya existe
				banderaId = true;
				msg = "IdTrabajo repetido";
				break;
			}
			else if(jobs.getNombreTrabajo().toUpperCase().equals(j.getNombreTrabajo().toUpperCase())) {
				// El nombre de Trabajo ya esta registrado
				nombreTrabajo = true;
				msg = "El trabajo ya existe";
				break;
			}else if (jobs.getSalario() <= 0) {
				//No se debe agregar un salario en 0 o negativo
				salario = true;
				msg = "No se pueden salarios negativos";
				break;
			}

		} if(!nombreTrabajo && !salario && !banderaId) {
			jobsRepository.save(jobs);
		}
		return msg;
	}
	
	
	
}

