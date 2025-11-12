package com.reserva.condominios.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.reserva.condominios.model.Usuario;

public interface UserRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByUsername(String username);
    
    boolean existsByUsername(String username);
}

