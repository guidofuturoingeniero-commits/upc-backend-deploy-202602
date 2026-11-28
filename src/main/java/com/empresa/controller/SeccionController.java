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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.dto.SeccionReporteDto;
import com.empresa.entity.Seccion;
import com.empresa.service.SeccionService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/secciones")
@CrossOrigin(origins = {AppSettings.URL_CROSS_ORIGIN, AppSettings.URL_CROSS_ORIGIN_RENDER})
@RequiredArgsConstructor
public class SeccionController {

    private final SeccionService seccionService;

    @GetMapping
    public ResponseEntity<List<Seccion>> listar() {
        return ResponseEntity.ok(seccionService.listarSecciones());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Seccion> buscarPorId(@PathVariable Integer id) {
        return seccionService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Seccion> registrar(@RequestBody Seccion seccion) {
        Seccion nuevaSeccion = seccionService.registrarSeccion(seccion);
        return ResponseEntity.ok(nuevaSeccion);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Seccion> actualizar(@PathVariable Integer id, @RequestBody Seccion seccion) {
        if (!seccionService.buscarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        seccion.setIdSeccion(id);
        Seccion seccionActualizada = seccionService.registrarSeccion(seccion);
        return ResponseEntity.ok(seccionActualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (!seccionService.buscarPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        seccionService.eliminarSeccion(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/consulta")
    public ResponseEntity<List<Seccion>> consulta(
            @RequestParam(name = "curso", defaultValue = "-1") Integer cursoId,
            @RequestParam(name = "periodo", defaultValue = "-1") Integer periodoId) {
        return ResponseEntity.ok(seccionService.consultaPorCursoPeriodo(cursoId, periodoId));
    }

    @GetMapping("/grafico/curso")
    public ResponseEntity<List<SeccionReporteDto>> graficoPorCurso() {
        return ResponseEntity.ok(seccionService.cantidadPorCurso());
    }
}