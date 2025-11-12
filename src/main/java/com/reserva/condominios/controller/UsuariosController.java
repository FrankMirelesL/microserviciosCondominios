package com.reserva.condominios.controller;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reserva.condominios.repository.VisitaRepository;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.reserva.condominios.dto.AvisoRequest;
import com.reserva.condominios.dto.VisitaRequest;
import com.reserva.condominios.model.Aviso;
import com.reserva.condominios.model.Condominio;
import com.reserva.condominios.model.UnidadHabitacional;
import com.reserva.condominios.model.Usuario;
import com.reserva.condominios.model.Visita;
import com.reserva.condominios.repository.AvisoRepository;
import com.reserva.condominios.repository.CondominioRepository;
import com.reserva.condominios.repository.UnidadRepository;
import com.reserva.condominios.repository.UserRepository;


@RestController
@RequestMapping("/condominio")
public class UsuariosController {
    
    @Autowired
    private VisitaRepository visitaRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CondominioRepository condominioRepository;

    @Autowired
    private UnidadRepository unidadRepository;

    @Autowired
    private AvisoRepository avisoRepository;

    @PostMapping("/servicios/registrarVisita")
    public String registrarVisita(@RequestBody VisitaRequest visita) {
        Optional<Usuario> usuario = userRepository.findByUsername(visita.getRegistradaPor());
        Optional<UnidadHabitacional> unidad = unidadRepository.findByNumero(visita.getNumeroUnidad());
        if (!usuario.isPresent() && !unidad.isPresent()) {
            return "Error: Usuario y Unidad no encontrados";
        }
        else if (!usuario.isPresent()) {
            return "Error: Usuario no encontrado";
        }
        else if (!unidad.isPresent()) {
            return "Error: Unidad no encontrada";
        }
        else{
            Visita nuevaVisita = new Visita(null,
                    visita.getNombreVisitante(),
                    visita.getFechaHoraEntrada(),
                    "2025-10-20T10:00:00",
                    usuario.get(),
                    unidad.get());
                    visitaRepository.save(nuevaVisita);
        }
        return "Registro de visita exitoso";
    }

    @PostMapping("/servicios/registrarAvisos")
    public String registrarAvisos(@RequestBody AvisoRequest aviso) {
        Optional<Usuario> usuario = userRepository.findByUsername(aviso.getPublicadaPor());
        Optional<Condominio> condominio = condominioRepository.findByNombre(aviso.getNombreCondominio());
        Optional<UnidadHabitacional> unidad = unidadRepository.findByNumero(aviso.getNumeroUnidad());
        if (!usuario.isPresent() && !unidad.isPresent() && !condominio.isPresent()) {
            return "Error: Usuario,Unidad y Condominio no encontrados";
        }
        else if (!usuario.isPresent()) {
            return "Error: Usuario no encontrado";
        }
        else if (!unidad.isPresent()) {
            return "Error: Unidad no encontrada";
        }
         else if (!condominio.isPresent()) {
            return "Error: Condominio no encontrado";
        }
        else{
            Aviso nuevoaviso = new Aviso(null,
                    aviso.getTitulo(),
                    aviso.getDescripcion(),
                    LocalDate.now().toString(),
                    condominio.get(),
                    usuario.get(),
                    null);
                    avisoRepository.save(nuevoaviso);
        }
        return "Registro de aviso publicado";
    }
    
    
}
