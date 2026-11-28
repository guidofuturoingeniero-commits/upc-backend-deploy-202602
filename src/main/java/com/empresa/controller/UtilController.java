package com.empresa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.dto.UsuarioResponseDto;
import com.empresa.entity.Curso;
import com.empresa.entity.DataCatalogo;
import com.empresa.entity.Estudiante;
import com.empresa.entity.Profesor;
import com.empresa.entity.Seccion;
import com.empresa.service.CursoService;
import com.empresa.service.DataCatalogoService;
import com.empresa.service.EstudianteService;
import com.empresa.service.ProfesorService;
import com.empresa.service.SeccionService;
import com.empresa.service.UsuarioService;
import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/util")
@RequiredArgsConstructor
@CrossOrigin(origins = {AppSettings.URL_CROSS_ORIGIN, AppSettings.URL_CROSS_ORIGIN_RENDER})
public class UtilController {

	private final DataCatalogoService dataCatalogoService;
	private final UsuarioService usuarioService;
	private final CursoService cursoService;
	private final ProfesorService profesorService;
	private final EstudianteService estudianteService;
	private final SeccionService seccionService;

	// ---------------------------------------------------------------
	// Combos de claves foraneas hacia otras tablas
	// ---------------------------------------------------------------

	// Estudiante (idUsuario), Profesor (idUsuario)
	@GetMapping("/listaUsuarios")
	@ResponseBody
	public List<UsuarioResponseDto> listaUsuarios() {
		return usuarioService.listaUsuarios();
	}

	// Seccion (idCurso)
	@GetMapping("/listaCursos")
	@ResponseBody
	public List<Curso> listaCursos() {
		return cursoService.listarCursos();
	}

	// Seccion (idProfesor)
	@GetMapping("/listaProfesores")
	@ResponseBody
	public List<Profesor> listaProfesores() {
		return profesorService.listarProfesores();
	}

	// Matricula (idEstudiante)
	@GetMapping("/listaEstudiantes")
	@ResponseBody
	public List<Estudiante> listaEstudiantes() {
		return estudianteService.listarEstudiantes();
	}

	// Matricula (idSeccion)
	@GetMapping("/listaSecciones")
	@ResponseBody
	public List<Seccion> listaSecciones() {
		return seccionService.listarSecciones();
	}

	// ---------------------------------------------------------------
	// Combos de claves foraneas hacia datacatalogo
	// ---------------------------------------------------------------

	// Curso (idNivel)
	@GetMapping("/listaNivelAcademico")
	@ResponseBody
	public List<DataCatalogo> listaNivelAcademico() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_01_NIVEL_ACADEMICO);
	}

	// Seccion (idPeriodo)
	@GetMapping("/listaPeriodoAcademico")
	@ResponseBody
	public List<DataCatalogo> listaPeriodoAcademico() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_02_PERIODO_ACADEMICO);
	}

	// Matricula (idEstadoMatricula)
	@GetMapping("/listaEstadoDeMatricula")
	@ResponseBody
	public List<DataCatalogo> listaEstadoDeMatricula() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_03_ESTADO_DE_MATRICULA);
	}

	// Seccion (idJornada)
	@GetMapping("/listaJornada")
	@ResponseBody
	public List<DataCatalogo> listaJornada() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_05_JORNADA);
	}

	// Curso (idAreaCurso)
	@GetMapping("/listaAreaDeCurso")
	@ResponseBody
	public List<DataCatalogo> listaAreaDeCurso() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_06_AREA_DE_CURSO);
	}

	// Estudiante (idCarrera)
	@GetMapping("/listaCarrera")
	@ResponseBody
	public List<DataCatalogo> listaCarrera() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_07_CARRERA);
	}

	// Profesor (idTipoContrato)
	@GetMapping("/listaTipoDeContrato")
	@ResponseBody
	public List<DataCatalogo> listaTipoDeContrato() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_08_TIPO_DE_CONTRATO);
	}
}
