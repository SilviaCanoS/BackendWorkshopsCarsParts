package com.solera.pingpong.demo.repository;
 
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
 
import com.solera.pingpong.demo.models.Parts;
    @Repository
    public interface PartsRepository extends CrudRepository<Parts, Long> {
    Parts findById(long partId); // Método para encontrar un Parts por su ID
}
