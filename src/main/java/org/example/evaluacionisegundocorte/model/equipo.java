package org.example.evaluacionisegundocorte.model;

import jakarta.persistence.*;

@Entity
@Table(name="equipo", schema = "inventario")
public class equipo
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private static long id;

    @Column(name = "codigo", nullable = false, length = 10)
    private String codigo;

    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Column(name="marca", nullable = false, length = 150)
    private String marca;

    @Column(name ="estado", nullable = false, length = 10)
    private String estado;

    @Column(name = "cantidad", nullable = false)
    private int cantidad;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_tipo", nullable = false)
    private tipo_equipo tipo_equipo;


    public equipo(String codigo, String nombre, String marca, String estado, int cantidad, tipo_equipo tipo_equipo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.estado = estado;
        this.cantidad = cantidad;
        this.tipo_equipo = tipo_equipo;
    }

    public equipo() {

    }

    public static long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public tipo_equipo getTipo_equipo() {
        return tipo_equipo;
    }

    public void setTipo_equipo(tipo_equipo tipo_equipo) {
        this.tipo_equipo = tipo_equipo;
    }
}
