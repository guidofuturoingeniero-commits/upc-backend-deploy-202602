package com.empresa.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;

import com.empresa.dto.UsuarioResponseDto;
import com.empresa.dto.UsuarioRegistroDto;
import com.empresa.service.UsuarioService;

import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuario")
@CrossOrigin(origins = {AppSettings.URL_CROSS_ORIGIN, AppSettings.URL_CROSS_ORIGIN_RENDER})
@RequiredArgsConstructor
public class UsuarioController {

	private final UsuarioService usuarioService;

	
	@GetMapping("/porId/{idUsuario}")
	public ResponseEntity<?> buscaUsuario(@PathVariable int idUsuario) {
		 UsuarioResponseDto objDto = usuarioService.buscaPorId(idUsuario);
		 return ResponseEntity.ok(objDto);
	}

	@PostMapping
	public ResponseEntity<?> registrar(@RequestBody UsuarioRegistroDto dto) {
		try {
			UsuarioResponseDto registrado = usuarioService.registrar(dto);
			java.util.Map<String, Object> response = new java.util.HashMap<>();
			response.put("mensaje", "Usuario registrado correctamente");
			response.put("data", registrado);
			return ResponseEntity.status(HttpStatus.CREATED).body(response);
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body(
					java.util.Map.of("mensaje", ex.getMessage()));
		}
	}
}
