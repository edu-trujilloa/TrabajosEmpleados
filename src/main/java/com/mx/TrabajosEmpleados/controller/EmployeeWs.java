package com.mx.TrabajosEmpleados.controller;

import java.time.LocalDate;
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
import com.mx.TrabajosEmpleados.service.EmployeeServImp;

@RestController
@RequestMapping(path = "EmployeesWs")
@CrossOrigin
public class EmployeeWs {

	
	@Autowired
	private EmployeeServImp employeeServImp;
	
	//http://localhost:9000/EmployeesWs/mostrar
	@GetMapping(path ="mostrar")
	public List<Employees>mostrar(){
		return employeeServImp.mostrar();
	}
	
	
	
	//http://localhost:9000/EmployeesWs/guardar
	@PostMapping (path ="guardar")
	public ResponseEntity<?>guardar(@RequestBody Employees empleado){
		try {
			String response = employeeServImp.guardar(empleado);
			if (response.equals("idEmpleado repetido"))
				return new ResponseEntity<String>("El id del Empleado ya existe", HttpStatus.OK);
			else if (response.equals("Este nombre de empleado ya existe"))
				return new ResponseEntity<String>("No se ha podido guardar porque ya existe"
						+ " ese nombre de empleado",HttpStatus.OK);
			else if (response.equals("Error de genero"))
				return new ResponseEntity<String>("No se ha podido guardar porque ingresa un id "
						+ "de genero no valido",HttpStatus.OK);			
			else if (response.equals("El empleado no es mayor de edad"))
				return new ResponseEntity<String>("No se ha podido guardar porque el empleado"
						+ " debe ser mayor de edad",HttpStatus.OK);
			else if (response.equals("Este Apellido de empleado ya existe"))
				return new ResponseEntity<String>("No se ha podido guardar porque ya existe"
						+ " ese Apellido de Empleado",HttpStatus.OK);
			else if (response.equals("No existe el trabajo ingresado"))
				return new ResponseEntity<String>("No se ha podido guardar porque no existe"
						+ " ese id de Trabajo",HttpStatus.OK);
			else return new ResponseEntity<Employees>(empleado, HttpStatus.CREATED);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al guardar " + e.getMessage(), HttpStatus.OK);
		}
	}

	//http://localhost:9000/EmployeesWs/buscarXtrabajo
	@PostMapping(path = "buscarXtrabajo")
	public List<Employees>buscarXtrabajo(@RequestBody Employees employee){
		return employeeServImp.buscarXtrabajo(employee.getTrabajo().getNombreTrabajo());
	}

	
	
}
