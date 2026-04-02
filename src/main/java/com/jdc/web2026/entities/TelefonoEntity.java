package com.jdc.web2026.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.io.Serializable;

@Entity
@Table(name = "telefono")
public class TelefonoEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idtelefono")
    private Integer idTelefono;

    @Nonnull
    @Size(min = 1, max = 15)
    @Column(name = "tipo", nullable = false, length = 15)
    private String tipo;

    @Nonnull
    @Size(min = 1, max = 45)
    @Column(name = "numero", nullable = false, length = 45)
    private String numero;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idseccional", nullable = false)
    private SeccionalEntity seccional;



    public Integer getIdTelefono() {
        return idTelefono;
    }

    public void setIdTelefono(Integer idTelefono) {
        this.idTelefono = idTelefono;
    }

    @Nonnull
    public String getTipo() {
        return tipo;
    }

    public void setTipo(@Nonnull String tipo) {
        this.tipo = tipo;
    }

    @Nonnull
    public String getNumero() {
        return numero;
    }

    public void setNumero(@Nonnull String numero) {
        this.numero = numero;
    }

    public SeccionalEntity getSeccional() {
        return seccional;
    }

    public void setSeccional(SeccionalEntity seccional) {
        this.seccional = seccional;
    }
}

