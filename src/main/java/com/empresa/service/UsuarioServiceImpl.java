package com.empresa.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.empresa.dto.UsuarioResponseDto;
import com.empresa.dto.UsuarioRegistroDto;
import com.empresa.entity.Rol;
import com.empresa.entity.Usuario;
import com.empresa.entity.UsuarioHasRol;
import com.empresa.entity.UsuarioHasRolPK;
import com.empresa.repository.RolRepository;
import com.empresa.repository.UsuarioRepository;
import com.empresa.repository.UsuarioHasRolRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService{

	private final UsuarioRepository repository;
	private final RolRepository rolRepository;
	private final UsuarioHasRolRepository usuarioHasRolRepository;
	private final PasswordEncoder passwordEncoder;
	
	@Override
	public UsuarioResponseDto buscaPorId(int idUsuario) {
		Usuario objUsuario = repository.findById(idUsuario).orElse(null);
		if (objUsuario == null) {
			return null;
		}else {
			UsuarioResponseDto objDto = new UsuarioResponseDto();
			objDto.setIdUsuario(objUsuario.getIdUsuario());
			objDto.setNombreCompleto(
					objUsuario.getNombres().
					concat(" ").
					concat(objUsuario.getApellidos()));
			objDto.setDni(objUsuario.getDni());
			objDto.setCorreo(objUsuario.getCorreo());
			return objDto;
		}
	}

	@Override
	public List<UsuarioResponseDto> listaUsuarios() {
		return repository.findAll().stream().map(u -> new UsuarioResponseDto(
				u.getIdUsuario(), u.getNombreCompleto(), u.getDni(), u.getCorreo())).toList();
	}

	@Override
	public UsuarioResponseDto registrar(UsuarioRegistroDto dto) {
		if (repository.findByLogin(dto.getLogin()).isPresent()) {
			throw new IllegalArgumentException("El login ya existe");
		}

		Usuario usuario = new Usuario();
		usuario.setNombres(dto.getNombres());
		usuario.setApellidos(dto.getApellidos());
		usuario.setDni(dto.getDni());
		usuario.setLogin(dto.getLogin());
		usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
		usuario.setCorreo(dto.getCorreo());
		usuario = repository.save(usuario);

		if (dto.getIdRoles() != null) {
			for (Integer idRol : dto.getIdRoles()) {
				Rol rol = rolRepository.findById(idRol).orElse(null);
				if (rol != null) {
					UsuarioHasRolPK pk = new UsuarioHasRolPK(usuario.getIdUsuario(), idRol);
					usuarioHasRolRepository.save(new UsuarioHasRol(pk, usuario, rol));
				}
			}
		}
		return buscaPorId(usuario.getIdUsuario());
	}

}
