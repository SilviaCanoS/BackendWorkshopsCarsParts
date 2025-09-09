package com.solera.pingpong.demo.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity //se mapea a una tabla de la base de datos
@Getter //se generan los getters
@Setter //se generan los setters
@AllArgsConstructor //se genera un constructor con todos los atributos
@NoArgsConstructor //se genera un constructor sin atributos
public class Workshop {
    @Id //indica que workshopId es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long workshopId;
    String name;
    String description;

    @OneToMany(mappedBy = "workshop") //indica que hay una relación uno a muchos con la entidad Vehicles
    //mappedBy indica que la relación está mapeada por el atributo workshop en la entidad Vehicles
    private List<Vehicles> vehicles;
}
