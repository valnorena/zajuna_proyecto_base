package com.zajuna.gestionaprendices.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Entidad que representa un aprendiz de la plataforma Zajuna.
 * Se mapea a la tabla 'aprendices' en la base de datos zajuna_db.
 *
 * Proyecto: Reestructuración de la Arquitectura Web e Interfaz de Zajuna
 * Estándar: ISO/IEC 25010
 *
 * @author Valentina Noreña Gómez
 * @version 1.0
 */
@Entity
@Table(name = "aprendices")
public class Aprendiz {

    /** Identificador único del aprendiz (clave primaria, autogenerada). */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nombre del aprendiz. No puede ser nulo. */
    @Column(nullable = false, length = 100)
    private String nombre;

    /** Apellido del aprendiz. No puede ser nulo. */
    @Column(nullable = false, length = 100)
    private String apellido;

    /** Correo electrónico institucional. Único por aprendiz. */
    @Column(nullable = false, unique = true, length = 150)
    private String correo;

    /** Número de ficha de formación SENA. */
    @Column(length = 20)
    private String ficha;

    /** Estado del aprendiz: ACTIVO o INACTIVO. */
    @Column(length = 20)
    private String estado = "ACTIVO";

    /** Fecha y hora en que se registró el aprendiz en el sistema. */
    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro = LocalDateTime.now();

    // =============================================
    // Getters y Setters (camelCase según estándar)
    // =============================================

    /**
     * Obtiene el ID del aprendiz.
     * @return id identificador único
     */
    public Long getId() { return id; }

    /**
     * Establece el ID del aprendiz.
     * @param id identificador único
     */
    public void setId(Long id) { this.id = id; }

    /**
     * Obtiene el nombre del aprendiz.
     * @return nombre
     */
    public String getNombre() { return nombre; }

    /**
     * Establece el nombre del aprendiz.
     * @param nombre nombre del aprendiz
     */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /**
     * Obtiene el apellido del aprendiz.
     * @return apellido
     */
    public String getApellido() { return apellido; }

    /**
     * Establece el apellido del aprendiz.
     * @param apellido apellido del aprendiz
     */
    public void setApellido(String apellido) { this.apellido = apellido; }

    /**
     * Obtiene el correo del aprendiz.
     * @return correo
     */
    public String getCorreo() { return correo; }

    /**
     * Establece el correo del aprendiz.
     * @param correo correo electrónico institucional
     */
    public void setCorreo(String correo) { this.correo = correo; }

    /**
     * Obtiene la ficha de formación.
     * @return ficha
     */
    public String getFicha() { return ficha; }

    /**
     * Establece la ficha de formación.
     * @param ficha número de ficha SENA
     */
    public void setFicha(String ficha) { this.ficha = ficha; }

    /**
     * Obtiene el estado del aprendiz.
     * @return estado (ACTIVO / INACTIVO)
     */
    public String getEstado() { return estado; }

    /**
     * Establece el estado del aprendiz.
     * @param estado estado actual del aprendiz
     */
    public void setEstado(String estado) { this.estado = estado; }

    /**
     * Obtiene la fecha de registro del aprendiz.
     * @return fechaRegistro
     */
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }

    /**
     * Establece la fecha de registro.
     * @param fechaRegistro fecha y hora de registro
     */
    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}