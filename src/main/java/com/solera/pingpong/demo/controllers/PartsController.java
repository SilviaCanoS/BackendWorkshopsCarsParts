package com.solera.pingpong.demo.controllers;
 
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;

import com.solera.pingpong.demo.models.Parts;
import com.solera.pingpong.demo.models.Vehicles;
import com.solera.pingpong.demo.repository.PartsRepository;
import com.solera.pingpong.demo.repository.VehiclesRepository;
 
import org.springframework.web.bind.annotation.PutMapping;
 
@RestController // Indica que esta clase es un controlador REST
@RequestMapping("/api/v1") // Define la ruta base para las solicitudes a este controlador
public class PartsController {
   
     private final VehiclesRepository vehiclesRepository;
 
    private final PartsRepository repository; // Repositorio para acceder a los datos de Parts
    public PartsController(PartsRepository partsRepository, VehiclesRepository vehiclesRepository) { // Constructor que inyecta el repositorio
        repository = partsRepository;
        this.vehiclesRepository=vehiclesRepository;
    }
 
    @GetMapping("/part/{id}") // Mapea las solicitudes GET a la ruta /part/{id} para obtener un la parte del vehiculo por su ID
    public ResponseEntity<Parts> onePart(@PathVariable long id) { //Extrae un valor de la URI
        Parts partsContainer = repository.findById(id); // Aquí se asume que el workshopId es 0, ya que no se está utilizando en este método
        return new ResponseEntity<>(partsContainer, partsContainer != null ? HttpStatus.OK : HttpStatus.NOT_FOUND);
    }
 
   @GetMapping("/part") // Mapea las solicitudes GET a la ruta /parts para obtener todas las partes
    public ResponseEntity<List<Parts>> allParts() { // Devuelve una lista de todas las partes
        List<Parts> parts = (List<Parts>) repository.findAll();
        return new ResponseEntity<>(parts, parts.isEmpty() ? HttpStatus.NO_CONTENT : HttpStatus.OK);
    }
 
    @PostMapping("/part")// Mapea las solicitudes Post a la ruta /part para crear un nuevo vehiculo
    public ResponseEntity<Parts> newPart(@RequestBody Parts part){
        if (part.getName()==null || part.getName().trim().equals("") || part.getDescription()==null
            ||part.getDescription().trim().equals("") || part.getVehicles() == null 
            || part.getVehicles().getVehicleId() <= 0) // Verifica que los campos no estén vacíos
            return new ResponseEntity<>((Parts) null, HttpStatus.BAD_REQUEST);

        Long vehicleId = part.getVehicles().getVehicleId();
        if(!vehiclesRepository.existsById(vehicleId))
            return new ResponseEntity <> ((Parts) null, HttpStatus.NOT_FOUND);

        Vehicles vehicle = vehiclesRepository.findById(vehicleId).orElse(null);
        part.setVehicles(vehicle); // Asocia la parte con el vehículo
        vehicle.getParts().add(part); // Añade la parte a la lista de partes del vehículo
        vehiclesRepository.save(vehicle); // Guarda el vehículo actualizado        
        repository.save(part);
        return new ResponseEntity<>(part, HttpStatus.CREATED);
    }
 
 
    //Solo se puede cambiar el nombre y la descripcion
    @PutMapping("/part/{id}")// Mapea las solicitudes Put a la ruta /workshop/vehicle/{id} para actualizar un vehiculo existente
        public ResponseEntity<Parts> changePart(@PathVariable long id, @RequestBody Parts part) {
        if (part.getName()==null || part.getName().trim().equals("") || part.getDescription()==null
            || part.getDescription().trim().equals("")) 
            return new ResponseEntity<>((Parts) null, HttpStatus.BAD_REQUEST);
        
        if(!vehiclesRepository.existsById(id))
            return new ResponseEntity<>((Parts) null, HttpStatus.NOT_FOUND);
        
        Parts existPart= repository.findById(id);
        existPart.setName(part.getName());
        existPart.setDescription(part.getDescription());
        repository.save(existPart);
        return new ResponseEntity <> (existPart, HttpStatus.OK);
    }
 
   
    @DeleteMapping("/part/{id}")// Mapea las solicitudes Delete a la ruta /part/{id} para eliminar la parte de vehiculo existente
    public ResponseEntity<Parts> offPart(@PathVariable long id) {
        if(!repository.existsById(id)) return new ResponseEntity<>((Parts) null, HttpStatus.NOT_FOUND);
        
        Parts partsContainer = repository.findById(id);
        Vehicles vehicle = vehiclesRepository.findById(partsContainer.getVehicles().getVehicleId());
        vehicle.getParts().removeIf(item -> item.getPartId() == id);
        vehiclesRepository.save(vehicle); // Guarda el vehículo actualizado
        repository.deleteById(id);
        return new ResponseEntity<>(partsContainer, HttpStatus.OK);
    }
   
    @DeleteMapping("/part")
    public ResponseEntity<String> offAllParts() {
        List<Parts> parts = (List<Parts>) repository.findAll();
        if (parts.isEmpty()) return new ResponseEntity<>("Nothing to delete", HttpStatus.NOT_FOUND);

        parts.forEach(item -> {
            Vehicles vehicle = vehiclesRepository.findById(item.getVehicles().getVehicleId());
            vehicle.getParts().removeIf(part -> part.getPartId() == item.getPartId());
            vehiclesRepository.save(vehicle); // Guarda el vehículo actualizado
            repository.deleteById(item.getPartId());
        });
        return new ResponseEntity<>("All parts deleted", HttpStatus.OK);
    }
}
