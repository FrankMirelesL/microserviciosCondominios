package com.reserva.condominios.controller;

import com.reserva.condominios.model.Usuario;
import com.reserva.condominios.repository.UserRepository;
import com.reserva.condominios.utils.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.reserva.condominios.dto.RegistroUserRequest;
import com.reserva.condominios.dto.UsuarioRequest;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder encoder;
    @Autowired
    JwtUtil jwtUtils;
    @PostMapping("/logueo")
    public String authenticateUser(@RequestBody UsuarioRequest user) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getContraseña()
                )
        );
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return jwtUtils.generateToken(userDetails.getUsername());
    }
    @PostMapping("/registro")
    public String registerUser(@RequestBody RegistroUserRequest user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            return "Error: El nombre de usuario ya fue asignado!";
        }
        // Se crea un nuevo usuario
        Usuario newUser = new Usuario(
                null,
                user.getUsername(),
                encoder.encode(user.getContraseña()),
                user.getNombre(),
                user.getApellido(),
                user.getTipo(),
                user.getTelefono(),
                user.getCorreo(),null,null,null,null,null,null
        );
        userRepository.save(newUser);
        return "Se registro correctamente al usuario!";
    }
}