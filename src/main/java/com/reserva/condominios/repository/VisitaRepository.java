package com.reserva.condominios.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.reserva.condominios.model.Visita;

public interface VisitaRepository extends JpaRepository<Visita, Integer> {
    
    @Query("SELECT v FROM Visita v WHERE v.unidad.condominio.nombre = :nombreCondominio")
    List<Visita> listaDeVisitasPorCondominio(@Param("nombreCondominio") String nombreCondominio);
    
}
