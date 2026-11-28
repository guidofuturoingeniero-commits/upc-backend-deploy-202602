package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.entity.Rol;

public interface RolRepository extends JpaRepository<Rol, Integer> {
    List<Rol> findByEstado(String estado);
}
