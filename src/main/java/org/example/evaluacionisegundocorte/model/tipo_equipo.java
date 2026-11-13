package org.example.evaluacionisegundocorte.model;


import jakarta.persistence.*;
import javafx.fxml.FXML;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="tipo_equipo", schema = "inventario")
public class tipo_equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id_tipo;

    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Column(name = "descripcion", nullable = false, length = 250)
    private String descripcion;

    @OneToMany(mappedBy = "tipo_equipo", fetch = FetchType.LAZY)
    private List<equipo> equipos = new ArrayList<>();


    public tipo_equipo(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public tipo_equipo() {

    }

    public Long getId() {
        return id_tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
