package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.empresa.dto.SeccionReporteDto;
import com.empresa.entity.Seccion;


public interface SeccionRepository extends JpaRepository<Seccion, Integer> {
    @Query("""
        select s from Seccion s
        where (:cursoId = -1 or s.curso.idCurso = :cursoId)
          and (:periodoId = -1 or s.periodo.idDataCatalogo = :periodoId)
        """)
    List<Seccion> consultaPorCursoPeriodo(
            @Param("cursoId") Integer cursoId,
            @Param("periodoId") Integer periodoId);

    @Query("""
        select new com.empresa.dto.SeccionReporteDto(s.curso.nombre, count(s))
        from Seccion s
        group by s.curso.nombre
        order by count(s) desc
        """)
    List<SeccionReporteDto> cantidadPorCurso();
}