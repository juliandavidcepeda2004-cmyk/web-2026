package com.jdc.web2026.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "seccional")
public class SeccionalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSeccional;

    private String nombre;

    private String direccion; // ← campo faltante

    @ManyToOne
    @JoinColumn(name = "iduniversidad", nullable = false)
    private UniversidadEntity universidad;

    public Long getIdSeccional() { return idSeccional; }
    public void setIdSeccional(Long idSeccional) { this.idSeccional = idSeccional; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public UniversidadEntity getUniversidad() { return universidad; }
    public void setUniversidad(UniversidadEntity universidad) { this.universidad = universidad; }
}