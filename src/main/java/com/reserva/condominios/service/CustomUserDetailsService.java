package com.reserva.condominios.service;

import com.reserva.condominios.model.Usuario;
import com.reserva.condominios.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;
@Service
public class CustomUserDetailsService  implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Usuario> user = userRepository.findByUsername(username);
        if(user.isPresent()){
            Usuario userFound = user.get();
           return new org.springframework.security.core.userdetails.User(
                userFound.getUsername(),
                userFound.getContraseña(),
                Collections.emptyList()
        );
        } else {
           throw new UsernameNotFoundException("El usuario no se encontro con : " + username);
        }        
    }
}
