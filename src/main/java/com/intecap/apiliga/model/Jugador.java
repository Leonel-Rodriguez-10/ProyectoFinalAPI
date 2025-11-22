package com.intecap.apiliga.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "jugadores")
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede tener más de 100 caracteres")
    private String nombre;

    @Min(value = 1, message = "El dorsal debe ser al menos 1")
    @Max(value = 99, message = "El dorsal no puede ser mayor a 99")
    private int dorsal;

    @NotNull(message = "La posición es obligatoria")
    @Enumerated(EnumType.STRING)
    private Position posicion;

    @NotBlank(message = "El equipo es obligatorio")
    @Size(max = 100, message = "El equipo no puede tener más de 100 caracteres")
    private String equipo;

    public Jugador() {
    }

    public Jugador(String nombre, int dorsal, Position posicion, String equipo) {
        this.nombre = nombre;
        this.dorsal = dorsal;
        this.posicion = posicion;
        this.equipo = equipo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    public Position getPosicion() {
        return posicion;
    }

    public void setPosicion(Position posicion) {
        this.posicion = posicion;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }
}
