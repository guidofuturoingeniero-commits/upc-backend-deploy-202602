package com.empresa.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.entity.Profesor;
import com.empresa.service.ProfesorService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/profesores")
@CrossOrigin(origins = {AppSettings.URL_CROSS_ORIGIN, AppSettings.URL_CROSS_ORIGIN_RENDER})
@RequiredArgsConstructor
public class ProfesorController {

    private final  ProfesorService profesorService;

    @GetMapping
    public ResponseEntity<List<Profesor>> listar() {
        return ResponseEntity.ok(profesorService.listarProfesores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profesor> buscarPorId(@PathVariable Integer id) {
        return profesorService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Profesor> registrar(@RequestBody Profesor profesor) {
        Profesor nuevoProfesor = profesorService.registrarProfesor(profesor);
        return ResponseEntity.ok(nuevoProfesor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Profesor> actualizar(@PathVariable Integer id, @RequestBody Profesor profesor) {
        if (!profesorService.buscarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        profesor.setIdProfesor(id);
        Profesor profesorActualizado = profesorService.registrarProfesor(profesor);
        return ResponseEntity.ok(profesorActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (!profesorService.buscarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        profesorService.eliminarProfesor(id);
        return ResponseEntity.ok().build();
    }
}