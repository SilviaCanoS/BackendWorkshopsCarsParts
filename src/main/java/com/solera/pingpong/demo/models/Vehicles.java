package com.solera.pingpong.demo.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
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
public class Vehicles {
    @Id //indica que id es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long vehicleId;
    String model;
    String brand;
    Integer vehicleYear;
    String color;
    String vin;

    @ManyToOne // Relación muchos a uno con Workshop
    private Workshop workshop;

    @OneToMany(mappedBy = "vehicles") // Relación uno a muchos con Parts
    private List<Parts> parts;
}
