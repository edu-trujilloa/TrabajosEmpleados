package com.mx.TrabajosEmpleados.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.TrabajosEmpleados.entity.Employees;
import com.mx.TrabajosEmpleados.entity.Jobs;
import com.mx.TrabajosEmpleados.service.JobsServImp;


@RestController
@RequestMapping(path = "JobsWs")
@CrossOrigin
public class JobsWs {

	
	@Autowired
	private JobsServImp jobsServImp;
	
	//http://localhost:9000/JobsWs/mostrar
	@GetMapping(path ="mostrar")
	public List<Jobs>mostrar(){
		return jobsServImp.mostrar();
	}
	
	
	//http://localhost:9000/JobsWs/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?>guardar(@RequestBody Jobs jobs){
		try {
			String response = jobsServImp.guardar(jobs);
			if (response.equals("El trabajo ya existe"))
				return new ResponseEntity<String>("Este trabajo ya existe", HttpStatus.OK);
			else if (response.equals("No se pueden salarios negativos"))
				return new ResponseEntity<String>("No se pueden salarios negativos", HttpStatus.OK);
			else if (response.equals("IdTrabajo repetido"))
				return new ResponseEntity<String>("El id de Trabajo ya existe", HttpStatus.OK);
			else if (response.equals("Guardado"))
				return new ResponseEntity<Jobs>(jobs, HttpStatus.CREATED);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al guardar " + e.getMessage(), HttpStatus.OK);
			}
		return null;
	}
	
	

	
}
