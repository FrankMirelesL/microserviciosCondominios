package com.reserva.condominios.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reserva.condominios.repository.UnidadRepository;
import com.reserva.condominios.repository.UserRepository;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.reserva.condominios.dto.CondominioRequest;
import com.reserva.condominios.dto.unidadRequest;
import com.reserva.condominios.model.Condominio;
import com.reserva.condominios.model.UnidadHabitacional;
import com.reserva.condominios.model.Usuario;
import com.reserva.condominios.repository.CondominioRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.reserva.condominios.dto.AvisosResponse;
import com.reserva.condominios.dto.VisitasResponse;
import com.reserva.condominios.model.Aviso;
import com.reserva.condominios.model.Visita;
import com.reserva.condominios.repository.AvisoRepository;
import com.reserva.condominios.repository.VisitaRepository;

@RestController
@RequestMapping("/condominio")
public class CondominioController {

    @Autowired
    UnidadRepository unidadRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    CondominioRepository condominioRepository;

    @Autowired
    VisitaRepository visitaRepository;

    @Autowired
    AvisoRepository avisoRepository;

    @PostMapping("/registro/condominios")
    public String registroCondominios(@RequestBody CondominioRequest condominio) {
        Optional<Condominio> condominioOpt = condominioRepository.findByNombre(condominio.getNombreCondominio());
        if (condominioOpt.isPresent()) {
            return "No se puede registrar el condominio, el nombre ya existe";
        }
        else{
            Condominio nuevoCondominio = new Condominio(null,
                condominio.getNombreCondominio(),
                condominio.getDireccion(),
                condominio.getTelefono(),
                condominio.getCorreoAdmin(),
                null, null, null, null);
            condominioRepository.save(nuevoCondominio);
            return "Condominio registrado correctamente";
        }
    }

    @PostMapping("/registro/unidades")
    public String registroUnidades(@RequestBody unidadRequest unidad) {
        Optional<Usuario> usuario = userRepository.findByUsername(unidad.getUsername());
        Optional<Condominio> condominio = condominioRepository.findByNombre(unidad.getNombreCondominio());
        if (usuario.isPresent() && condominio.isPresent()) {
            UnidadHabitacional nuevaUnidad = new UnidadHabitacional(null,
                    unidad.getNumero(),
                    usuario.get(),
                    condominio.get(),
                    null, null);
                    unidadRepository.save(nuevaUnidad);
            return "Se registro correctamente la unidad habitacional";
        } else {
            return "Error: No se pudo registrar la unidad habitacional, usuario o condominio no encontrado";
        }
    }

    @GetMapping("/servicios/obtenerAvisos")
    public ResponseEntity<?> obtenerAvisos(@RequestParam String nombreCondominio) {
        Optional<Condominio> condominio = condominioRepository.findByNombre(nombreCondominio);
        if (condominio.isPresent()) {
            List<Aviso> avisosList = avisoRepository.listaDeAvisosPorCondominio(nombreCondominio);
            List<AvisosResponse> avisos = avisosList.stream().map(v -> {
                AvisosResponse ar = new AvisosResponse();
                ar.setContenido(v.getContenido());
                ar.setTitulo(v.getTitulo());
                ar.setFechaPublicacion(v.getFechaPublicacion());
                return ar;
            }).toList();

            return ResponseEntity.ok(avisos);
        } else {
            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Condominio no encontrado");
            response.put("status", HttpStatus.NOT_FOUND.value());

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

     @GetMapping("/servicios/obtenerVisitas")
    public ResponseEntity<List<VisitasResponse>> obtenerVisitas(@RequestParam String nombreCondominio) {
        Optional<Condominio> condominio = condominioRepository.findByNombre(nombreCondominio);
        if (condominio.isPresent()) {
            List<Visita> visitasList = visitaRepository.listaDeVisitasPorCondominio(nombreCondominio);
            List<VisitasResponse> visitas = visitasList.stream().map(v -> {
                VisitasResponse vr = new VisitasResponse();
                vr.setNumeroUnidad(v.getUnidad().getNumero());
                vr.setNombreVisitante(v.getNombreVisitante());
                vr.setFechaHoraEntrada(v.getFechaHoraEntrada());
                vr.setFechaHoraSalida(v.getFechaHoraSalida());
                vr.setRegistradaPor(v.getRegistradaPor().getUsername());
                return vr;
            }).toList();
            return ResponseEntity.ok(visitas);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    

}
