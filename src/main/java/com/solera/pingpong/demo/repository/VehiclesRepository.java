package com.solera.pingpong.demo.repository;
 
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
 
import com.solera.pingpong.demo.models.Vehicles;
 
 
 
   
@Repository // Indica que esta interfaz es un repositorio de Spring
public interface VehiclesRepository extends CrudRepository<Vehicles, Long> {
    Vehicles findById(long vehicleId); // Método para encontrar un workshop por su ID
}
