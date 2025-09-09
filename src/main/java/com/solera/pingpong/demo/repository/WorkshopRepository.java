package com.solera.pingpong.demo.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.solera.pingpong.demo.models.Workshop;

@Repository // Indica que esta interfaz es un repositorio de Spring
public interface WorkshopRepository extends CrudRepository<Workshop, Long> {
    Workshop findById(long workshopId); // Método para encontrar un workshop por su ID
}
