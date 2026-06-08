package com.zajuna.gestionaprendices.repository;

import com.zajuna.gestionaprendices.model.Aprendiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la gestión de aprendices en la base de datos.
 * Extiende JpaRepository para heredar operaciones CRUD automáticas:
 * findAll(), save(), findById(), deleteById(), etc.
 * No requiere escribir SQL manualmente.
 *
 * @author Valentina Noreña Gómez
 * @version 1.0
 */
@Repository
public interface AprendizRepository extends JpaRepository<Aprendiz, Long> {
    // JpaRepository provee automáticamente los métodos básicos CRUD.
    // No es necesario agregar código adicional para las operaciones estándar.
}