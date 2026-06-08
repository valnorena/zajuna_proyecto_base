package com.zajuna.gestionaprendices.controller;

import com.zajuna.gestionaprendices.model.Aprendiz;
import com.zajuna.gestionaprendices.repository.AprendizRepository;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para la gestión de aprendices en la plataforma Zajuna.
 * Expone endpoints HTTP para las operaciones CRUD sobre aprendices.
 * Ruta base: /api/aprendices
 *
 * Proyecto: Reestructuración de la Arquitectura Web e Interfaz de Zajuna
 *
 * @author Valentina Noreña Gómez
 * @version 1.0
 */
@RestController
@RequestMapping("/api/aprendices")
public class AprendizController {

    /** Repositorio para el acceso a datos de aprendices. */
    private final AprendizRepository aprendizRepository;

    /**
     * Constructor del controlador con inyección de dependencia del repositorio.
     * @param aprendizRepository repositorio de aprendices
     */
    public AprendizController(AprendizRepository aprendizRepository) {
        this.aprendizRepository = aprendizRepository;
    }

    /**
     * Retorna la lista completa de aprendices registrados.
     * Método HTTP: GET
     * URL: /api/aprendices
     *
     * @return lista de todos los aprendices en formato JSON
     */
    @GetMapping
    public List<Aprendiz> listarAprendices() {
        return aprendizRepository.findAll();
    }

    /**
     * Busca y retorna un aprendiz por su ID.
     * Método HTTP: GET
     * URL: /api/aprendices/{id}
     *
     * @param id identificador único del aprendiz
     * @return el aprendiz encontrado o 404 si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<Aprendiz> obtenerAprendiz(@PathVariable Long id) {
        return aprendizRepository.findById(id)
                .map(aprendiz -> ResponseEntity.ok(aprendiz))
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Registra un nuevo aprendiz en el sistema.
     * Método HTTP: POST
     * URL: /api/aprendices
     * Body: JSON con datos del aprendiz
     *
     * @param aprendiz objeto Aprendiz recibido en el cuerpo de la petición
     * @return el aprendiz guardado con su ID asignado
     */
    @PostMapping
    public Aprendiz crearAprendiz(@RequestBody Aprendiz aprendiz) {
        return aprendizRepository.save(aprendiz);
    }

    /**
     * Elimina un aprendiz del sistema por su ID.
     * Método HTTP: DELETE
     * URL: /api/aprendices/{id}
     *
     * @param id identificador único del aprendiz a eliminar
     * @return respuesta 204 sin contenido si se eliminó correctamente
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAprendiz(@PathVariable Long id) {
        aprendizRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}