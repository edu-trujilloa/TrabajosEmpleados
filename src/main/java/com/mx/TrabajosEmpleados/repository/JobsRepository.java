package com.mx.TrabajosEmpleados.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.TrabajosEmpleados.entity.Jobs;

public interface JobsRepository extends JpaRepository<Jobs, Integer>{

}
