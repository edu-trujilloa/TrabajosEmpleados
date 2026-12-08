package com.mx.TrabajosEmpleados.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.TrabajosEmpleados.entity.Employees;

public interface EmployeesRepository extends JpaRepository<Employees, Integer>{
	
}
