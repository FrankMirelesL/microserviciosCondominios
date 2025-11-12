package com.reserva.condominios.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.reserva.condominios.model.UnidadHabitacional;

public interface UnidadRepository extends JpaRepository<UnidadHabitacional, Integer> {
    Optional<UnidadHabitacional> findByNumero(String numero);
}
