package com.reserva.condominios.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.reserva.condominios.model.Condominio;

public interface CondominioRepository extends JpaRepository<Condominio, Integer>{
    Optional<Condominio> findByNombre(String nombre);
}
