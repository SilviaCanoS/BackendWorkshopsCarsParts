package com.solera.pingpong.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity //se mapea a una tabla de la base de datos
@Getter //se generan los getters
@Setter //se generan los setters
@AllArgsConstructor //se genera un constructor con todos los atributos
@NoArgsConstructor //se genera un constructor sin atributos
public class Parts {
    @Id //indica que partId es la clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long partId;
    String name;
    String description;

    @ManyToOne // Relación muchos a uno con vehicles
    private Vehicles vehicles; // Relación con Vehicles
}
