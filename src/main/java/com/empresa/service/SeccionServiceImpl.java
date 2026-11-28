package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.dto.SeccionReporteDto;
import com.empresa.entity.Seccion;
import com.empresa.repository.SeccionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SeccionServiceImpl implements SeccionService {

    private final  SeccionRepository seccionRepository;

    @Override
    public List<Seccion> listarSecciones() {
        return seccionRepository.findAll();
    }

    @Override
    public Optional<Seccion> buscarPorId(Integer id) {
        return seccionRepository.findById(id);
    }

    @Override
    public Seccion registrarSeccion(Seccion seccion) {
        if (seccion.getEstado() == null) {
            seccion.setEstado("1");
        }
        return seccionRepository.save(seccion);
    }

    @Override
    public void eliminarSeccion(Integer id) {
        seccionRepository.deleteById(id);
    }

    @Override
    public List<Seccion> consultaPorCursoPeriodo(Integer cursoId, Integer periodoId) {
        return seccionRepository.consultaPorCursoPeriodo(
                cursoId == null ? -1 : cursoId,
                periodoId == null ? -1 : periodoId);
    }

    @Override
    public List<SeccionReporteDto> cantidadPorCurso() {
        return seccionRepository.cantidadPorCurso();
    }
}