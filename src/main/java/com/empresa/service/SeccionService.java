package com.empresa.service;

import com.empresa.entity.Seccion;
import com.empresa.dto.SeccionReporteDto;
import java.util.List;
import java.util.Optional;

public interface SeccionService {
    List<Seccion> listarSecciones();
    Optional<Seccion> buscarPorId(Integer id);
    Seccion registrarSeccion(Seccion seccion);
    void eliminarSeccion(Integer id);
    List<Seccion> consultaPorCursoPeriodo(Integer cursoId, Integer periodoId);
    List<SeccionReporteDto> cantidadPorCurso();
}