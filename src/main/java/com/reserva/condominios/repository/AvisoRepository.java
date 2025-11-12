package com.reserva.condominios.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.reserva.condominios.model.Aviso;


public interface AvisoRepository extends JpaRepository<Aviso, Integer> {

    @Query("SELECT v FROM Aviso v WHERE v.condominio.nombre = :nombreCondominio")
    List<Aviso> listaDeAvisosPorCondominio(@Param("nombreCondominio") String nombreCondominio);
    
}
