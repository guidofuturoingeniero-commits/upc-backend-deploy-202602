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

import com.empresa.entity.Estudiante;
import com.empresa.service.EstudianteService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/estudiantes")
@CrossOrigin(origins = {AppSettings.URL_CROSS_ORIGIN, AppSettings.URL_CROSS_ORIGIN_RENDER})
@RequiredArgsConstructor
public class EstudianteController {


    private final  EstudianteService estudianteService;

    @GetMapping
    public ResponseEntity<List<Estudiante>> listar() {
        return ResponseEntity.ok(estudianteService.listarEstudiantes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> buscarPorId(@PathVariable Integer id) {
        return estudianteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Estudiante> registrar(@RequestBody Estudiante estudiante) {
        Estudiante nuevoEstudiante = estudianteService.registrarEstudiante(estudiante);
        return ResponseEntity.ok(nuevoEstudiante);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Integer id, @RequestBody Estudiante estudiante) {
        if (!estudianteService.buscarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        estudiante.setIdEstudiante(id);
        Estudiante estudianteActualizado = estudianteService.registrarEstudiante(estudiante);
        return ResponseEntity.ok(estudianteActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (!estudianteService.buscarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        estudianteService.eliminarEstudiante(id);
        return ResponseEntity.ok().build();
    }
}