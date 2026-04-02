package com.jdc.web2026.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.io.Serial;
import java.io.Serializable;

@Entity
@Table(name ="universidades")
public class UniversidadEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "iduniversidad")
    private Integer idUniversidad;

    @Nonnull
    @Size(min = 1, max = 50)
    @Column(name= "nombre")
    private String nombre;

    @Nonnull
    @Size(min = 0, max = 14)
    @Column(name= "nit")
    private String nit;

    @Column(name= "estado")
    private Boolean estado;

    @Nonnull
    @Size(min = 1, max = 200)
    @Column (name="descripcion")
    private String descripcion;

    @OneToOne(mappedBy = "universidad")
    private RectorEntity rector;

    public Integer getIdUniversidad() {
        return idUniversidad;
    }

    public void setIdUniversidad(Integer idUniversidad) {
        this.idUniversidad = idUniversidad;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    @Nonnull
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(@Nonnull String descripcion) {
        this.descripcion = descripcion;
    }

    @Nonnull
    public String getNit() {
        return nit;
    }

    public void setNit(@Nonnull String nit) {
        this.nit = nit;
    }

    @Nonnull
    public String getNombre() {
        return nombre;
    }

    public void setNombre(@Nonnull String nombre) {
        this.nombre = nombre;
    }

    public RectorEntity getRector() {
        return rector;
    }

    public void setRector(RectorEntity rector) {
        this.rector = rector;
    }
}

