package com.reserva.condominios.controller;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reserva.condominios.dto.CondominioRequest;
import com.reserva.condominios.dto.unidadRequest;
import com.reserva.condominios.model.Condominio;
import com.reserva.condominios.repository.CondominioRepository;
import com.reserva.condominios.repository.UserRepository;
import com.reserva.condominios.repository.UnidadRepository;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.reserva.condominios.model.UnidadHabitacional;
import com.reserva.condominios.model.Usuario;


@RestController
@RequestMapping("/administracion")
public class AdministracionController {
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CondominioRepository condominioRepository;

    @Autowired
    private UnidadRepository unidadRepository;

    @PostMapping("/agregarCondominio")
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


    @PostMapping("/asignaUnidad")
    public String asignaUnidadUser(@RequestBody unidadRequest unidadReq) {
        Optional<Usuario> usuario = userRepository.findByUsername(unidadReq.getUsername());
        Optional<Condominio> condominio = condominioRepository.findByNombre(unidadReq.getNombreCondominio());
        if (usuario.isPresent() && condominio.isPresent()) {
            UnidadHabitacional nuevaUnidad = new UnidadHabitacional(null,
                    unidadReq.getNumero(),
                    usuario.get(),
                    condominio.get(),
                    null, null);
            unidadRepository.save(nuevaUnidad);
            return "Se asigno correctamente la unidad al usuario";
        } else {
            return "Error: No se pudo registrar la unidad habitacional, usuario o condominio no encontrado";
        }
    }
    
}
