package com.empresa.service;

import java.util.List;

import com.empresa.dto.UsuarioResponseDto;
import com.empresa.dto.UsuarioRegistroDto;

public interface UsuarioService {
	public abstract UsuarioResponseDto buscaPorId(int idUsuario);
	public abstract List<UsuarioResponseDto> listaUsuarios();
	public abstract UsuarioResponseDto registrar(UsuarioRegistroDto dto);
}
