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
 
import com.solera.pingpong.demo.models.Parts;
import com.solera.pingpong.demo.models.Vehicles;
import com.solera.pingpong.demo.models.Workshop;
import com.solera.pingpong.demo.repository.PartsRepository;
import com.solera.pingpong.demo.repository.WorkshopRepository;
import com.solera.pingpong.demo.repository.VehiclesRepository;
import org.springframework.web.bind.annotation.PutMapping;
 
 
@RestController // Indica que esta clase es un controlador REST
@RequestMapping("/api/v1") // Define la ruta base para las solicitudes a este controlador
public class WorkshopController {
 
    private final PartsRepository partsRepository;
 
    private final VehiclesRepository vehiclesRepository;
   
    private final WorkshopRepository repository; // Repositorio para acceder a los datos de Workshop
    public WorkshopController(WorkshopRepository workshopRepository, VehiclesRepository vehiclesRepository, PartsRepository partsRepository) { // Constructor que inyecta el repositorio
        repository = workshopRepository; // Constructor que inyecta el repositorio
        this.vehiclesRepository = vehiclesRepository; // Constructor que inyecta el repositorio
        this.partsRepository = partsRepository;
    }
 
    @GetMapping("/workshop/{id}") // Mapea las solicitudes GET a la ruta /workshop/{id} para obtener un taller por su ID
    public ResponseEntity<Workshop> oneWorkshop(@PathVariable long id) { //Extrae un valor de la URI
        Workshop workshopContainer = repository.findById(id);
        if (repository.existsById(id)) //Si lo encuentra, devuelve el nombre y la descripción del taller
            return new ResponseEntity<>(workshopContainer, org.springframework.http.HttpStatus.OK);
        else 
            return new ResponseEntity<>((Workshop) null, org.springframework.http.HttpStatus.NOT_FOUND); // Si no lo encuentra, devuelve un mensaje de error
    }
 
    @GetMapping("/workshop") // Mapea las solicitudes GET a la ruta /workshop para obtener todos los talleres
    public ResponseEntity<List<Workshop>> allWorkshops() { // Devuelve una lista de todos los talleres
        List<Workshop> workshops = (List<Workshop>) repository.findAll();
        if(workshops.isEmpty()) // Si no hay talleres, devuelve una lista con un taller por defecto
            return new ResponseEntity<>(List.of((Workshop) null), org.springframework.http.HttpStatus.NOT_FOUND);
        else // Si hay talleres, devuelve la lista de talleres
            return new ResponseEntity<>(workshops, org.springframework.http.HttpStatus.OK);
    }
 
 
    @PostMapping("/workshop")//Mapea la solicitud POST a la ruta /workshop para recibir el JSON del nuevo Workshop
    public ResponseEntity<Workshop> newWorkshop(@RequestBody Workshop workshop) {
        if  (workshop.getName()==null || workshop.getDescription()==null) //verificacion de workshop vacio
            return new ResponseEntity<>((Workshop) null, org.springframework.http.HttpStatus.BAD_REQUEST);
        else
        {
            repository.save(workshop); //almacena el nuevo objeto workshop creado
            return new ResponseEntity<>(workshop, org.springframework.http.HttpStatus.CREATED);
        }
    }
 
    @PutMapping("/workshop/{id}")// Mapea las solicitudes Put a la ruta /workshop/{id} para actualizar un vehiculo existente
    public ResponseEntity<Workshop> changeWorkshop(@PathVariable long id, @RequestBody Workshop workshop) {
        Workshop existWorkshop = repository.findById(id);
        if (existWorkshop == null) 
            return new ResponseEntity<>((Workshop) null, org.springframework.http.HttpStatus.NOT_FOUND);

        if  (workshop.getName()==null || workshop.getDescription()==null)
            return new ResponseEntity<>((Workshop) null, org.springframework.http.HttpStatus.BAD_REQUEST);
        
        existWorkshop.setName(workshop.getName());
        existWorkshop.setDescription(workshop.getDescription());
        repository.save(existWorkshop);
        return new ResponseEntity<>(workshop, org.springframework.http.HttpStatus.OK);
    }   
 
    @DeleteMapping("/workshop/{id}")
    public ResponseEntity<Workshop> offWorkShop(@PathVariable Long id) {
        Workshop workshop = repository.findById(id).orElse(null);
        if (workshop == null)
            return new ResponseEntity<>((Workshop) null, org.springframework.http.HttpStatus.BAD_REQUEST); 
       
        // Elimina cada vehículo asociado al taller antes de eliminar el taller
        List<Vehicles> vehiclesList = workshop.getVehicles();
        vehiclesList.forEach(vehicle -> {
            List<Parts> partsList = vehicle.getParts();
            partsList.forEach(partsRepository::delete); // Elimina las partes del vehículo antes de eliminarlo
            vehiclesRepository.delete(vehicle); // Elimina el vehículo antes de eliminarlo del taller
        });
 
        repository.deleteById(id);
        return new ResponseEntity<>(workshop, org.springframework.http.HttpStatus.OK); 
    }
 
}
