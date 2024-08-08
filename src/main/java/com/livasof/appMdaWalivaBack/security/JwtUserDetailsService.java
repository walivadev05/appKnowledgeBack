package com.livasof.appMdaWalivaBack.security;

import com.livasof.appMdaWalivaBack.model.Usuario;
import com.livasof.appMdaWalivaBack.repository.IUserRepo;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JwtUserDetailsService implements UserDetailsService {
//clase en la qe va estar expresado como springsecurity sabe en que tabla esta el usuario y los roles
// UserDetailsService interface tiene un metodo de spring scuryti loadUserByUsername que se va implementar y decirle
// a spring scurity aqui van estar los usuarios , claves, roles para que tenga visibilidad de donde se va traer esta informacion

    private final IUserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario user = repo.findOneByUsername(username);

        if(user == null){
            throw new UsernameNotFoundException(String.format("User not exists", username));
        }

        List<GrantedAuthority> roles = new ArrayList<>();
        user.getRoles().forEach(rol -> {
            roles.add(new SimpleGrantedAuthority(rol.getName()));
        });

        UserDetails ud = new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), roles);

        return ud;
    }
}
