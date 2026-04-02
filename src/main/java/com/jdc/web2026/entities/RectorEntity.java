package com.jdc.web2026.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name="rectores")
public class RectorEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rector_seq")
    @SequenceGenerator(name = "rector_seq", sequenceName = "rectores_idrector_seq", allocationSize = 1)
    @Column(name = "idrector")
    private Integer idrector;

    @Nonnull
    @Column(name="primerApellido")
    @Size(min = 0, max = 50)
    private String primerApellido;

    @Nonnull
    @Column(name="segundoApellido")
    @Size(min = 0, max = 50)
    private String segundoApellido;

    @Nonnull
    @Column(name="nombre")
    @Size(min = 0, max = 50)
    private String nombre;

    @Nonnull
    @Column(name="num_documento")
    private int num_documento;

    @Nonnull
    @Column(name="tipo")
    @Size(min = 0, max = 20)
    private String tipo;

    @Nonnull
    @Column(name="fecha_nacimiento")
    @DateTimeFormat(pattern="yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;

    @OneToOne
    @JoinColumn(name="iduniversidad", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private UniversidadEntity universidad;

    public Integer getIdrector() { return idrector; }
    public void setIdrector(Integer idrector) { this.idrector = idrector; }

    @Nonnull
    public String getNombre() { return nombre; }
    public void setNombre(@Nonnull String nombre) { this.nombre = nombre; }

    public int getNum_documento() { return num_documento; }
    public void setNum_documento(int num_documento) { this.num_documento = num_documento; }

    @Nonnull
    public String getPrimerApellido() { return primerApellido; }
    public void setPrimerApellido(@Nonnull String primerApellido) { this.primerApellido = primerApellido; }

    @Nonnull
    public String getSegundoApellido() { return segundoApellido; }
    public void setSegundoApellido(@Nonnull String segundoApellido) { this.segundoApellido = segundoApellido; }

    @Nonnull
    public String getTipo() { return tipo; }
    public void setTipo(@Nonnull String tipo) { this.tipo = tipo; }

    @Nonnull
    public Date getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(@Nonnull Date fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public UniversidadEntity getUniversidad() { return universidad; }
    public void setUniversidad(UniversidadEntity universidad) { this.universidad = universidad; }
}