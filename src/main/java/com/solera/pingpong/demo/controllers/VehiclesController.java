package com.solera.pingpong.demo.controllers;
 
import java.util.List;
 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.solera.pingpong.demo.models.Parts;
import com.solera.pingpong.demo.models.Vehicles;
import com.solera.pingpong.demo.models.Workshop;
import com.solera.pingpong.demo.repository.PartsRepository;
import com.solera.pingpong.demo.repository.VehiclesRepository;
import com.solera.pingpong.demo.repository.WorkshopRepository;
 
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.HttpStatus;
 
 
 
@RestController // Indica que esta clase es un controlador REST
@RequestMapping("/api/v1") // Define la ruta base para las solicitudes a este controlador
public class VehiclesController {
 
    private final PartsRepository partsRepository;
 
    private final WorkshopRepository workshopRepository;
 
    private final VehiclesRepository repository; // Repositorio para acceder a los datos de Vehicles
    public VehiclesController(VehiclesRepository vehiclesRepository, WorkshopRepository workshopRepository, PartsRepository partsRepository) { // Constructor que inyecta el repositorio
        repository = vehiclesRepository; // Constructor que inyecta el repositorio
        this.workshopRepository = workshopRepository; // Constructor que inyecta el repositorio
        this.partsRepository = partsRepository;
    }
 
    @GetMapping("/vehicle/{id}") // Mapea las solicitudes GET a la ruta /vehicle/{id} para obtener un vehiculo por su ID
    public ResponseEntity<Vehicles> oneVehicle(@PathVariable long id) { //Extrae un valor de la URI
        Vehicles vehiclesContainer = repository.findById(id); 
        return new ResponseEntity<>(vehiclesContainer, vehiclesContainer==null ? HttpStatus.NOT_FOUND : HttpStatus.OK);
    }
 
    @GetMapping("/vehicle") // Mapea las solicitudes GET a la ruta /vehicles para obtener todos los vehículos
    public ResponseEntity<List<Vehicles>> allVehicles() { // Devuelve una lista de todos los vehículos
        List<Vehicles> vehicles = (List<Vehicles>) repository.findAll();
        return new ResponseEntity<>(vehicles, vehicles.isEmpty() ? HttpStatus.NOT_FOUND : HttpStatus.OK);
    }
   
    @PostMapping("/vehicle")// Mapea las solicitudes Post a la ruta /vehicle para crear un nuevo vehiculo
    public ResponseEntity<Vehicles> newVehicle(@RequestBody Vehicles vehicle) {//se especifica la llave foranea workshopID en el request json
        if (vehicle.getModel()==null || vehicle.getModel().trim().equals("") || vehicle.getBrand()==null 
            || vehicle.getBrand().trim().equals("") || vehicle.getVehicleYear() == null 
            || vehicle.getVehicleYear() <= 1800 || vehicle.getColor()==null || vehicle.getColor().trim().equals("")
            || vehicle.getVin()==null || vehicle.getVin().trim().equals("") || vehicle.getWorkshop()==null
            || vehicle.getWorkshop().getWorkshopId() == null || vehicle.getWorkshop().getWorkshopId() <= 0) 
            return new ResponseEntity<>((Vehicles) null, HttpStatus.BAD_REQUEST);
           
        Long workshopId = vehicle.getWorkshop().getWorkshopId();
        if(!workshopRepository.existsById(workshopId)) return new ResponseEntity<>((Vehicles) null, HttpStatus.NOT_FOUND);
  
        Workshop workshop = workshopRepository.findById(workshopId).orElse(null);
        vehicle.setWorkshop(workshop);
        workshop.getVehicles().add(vehicle); // Añade el vehículo al taller
        repository.save(vehicle);
        workshopRepository.save(workshop); // Guarda el taller actualizado
        return new ResponseEntity <> (vehicle, HttpStatus.CREATED);
    }
   
    //Solo se actualizan los campos del vehiculo, no se actualiza el taller
    @PutMapping("/vehicle/{id}")// Mapea las solicitudes Put a la ruta /workshop/vehicle/{id} para actualizar un vehiculo existente
    public ResponseEntity<Vehicles> changeVehicle(@PathVariable long id, @RequestBody Vehicles vehicle) {
        if (vehicle.getModel()==null || vehicle.getModel().trim().equals("") || vehicle.getBrand()==null 
            || vehicle.getBrand().trim().equals("") || vehicle.getVehicleYear() == null 
            || vehicle.getVehicleYear() <= 1800 || vehicle.getColor()==null || vehicle.getColor().trim().equals("")
            || vehicle.getVin()==null || vehicle.getVin().trim().equals("")) 
            return new ResponseEntity<>((Vehicles) null, HttpStatus.BAD_REQUEST);
        
        if(!repository.existsById(id)) return new ResponseEntity<>((Vehicles) null, HttpStatus.NOT_FOUND);

        Vehicles existVehicle = repository.findById(id);
        existVehicle.setModel(vehicle.getModel());
        existVehicle.setBrand(vehicle.getBrand());
        existVehicle.setVehicleYear(vehicle.getVehicleYear());
        existVehicle.setColor(vehicle.getColor());
        existVehicle.setVin(vehicle.getVin());
        repository.save(existVehicle);
        return new ResponseEntity <> (existVehicle, HttpStatus.OK);
    }
 
   @DeleteMapping("/vehicle/{id}")// Mapea las solicitudes Delete a la ruta /vehicle/vehicle/{id} para eliminar un vehiculo existente
    public ResponseEntity<Vehicles> offVehicle(@PathVariable Long id) {
        if(!repository.existsById(id)) return new ResponseEntity<>((Vehicles) null, HttpStatus.NOT_FOUND);

        Vehicles vehicle = repository.findById(id).orElse(null);
        if (vehicle.getParts().isEmpty()) return new ResponseEntity<>((Vehicles) null, HttpStatus.CONFLICT);
 
        repository.deleteById(id);
        return new ResponseEntity<>(vehicle, HttpStatus.OK);
    }

    @DeleteMapping("/vehicle")// Mapea las solicitudes Delete a la ruta /vehicle/vehicle/{id} para eliminar un vehiculo existente
    public ResponseEntity<String> offAllVehicles() {
        List<Vehicles> vehicles = (List<Vehicles>) repository.findAll();
        if (vehicles.isEmpty()) return new ResponseEntity<>("Nothing to delete", HttpStatus.NOT_FOUND);

        vehicles.forEach(item -> {
            if (item.getParts().isEmpty()) repository.deleteById(item.getVehicleId());
        });
        return new ResponseEntity<>("All vehicles with no parts associated ha deleted successfully", HttpStatus.OK);

        Vehicles vehicle = repository.findById(id).orElse(null);
        if (vehicle.getParts().isEmpty()) return new ResponseEntity<>((Vehicles) null, HttpStatus.CONFLICT);
 
        repository.deleteById(id);
        return new ResponseEntity<>(vehicle, HttpStatus.OK);
    }
}
