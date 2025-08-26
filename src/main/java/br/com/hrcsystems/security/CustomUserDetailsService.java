package br.com.hrcsystems.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Simula um usuário fixo para testes
        if ("admin".equals(username)) {
            return User.builder()
                    .username("admin")
                    .password("{noop}admin123")  // A senha é armazenada sem criptografia no formato {noop} para testes
                    .roles("ADMIN")  // O usuário tem o papel de ADMIN
                    .build();
        } else if ("user".equals(username)) {
            return User.builder()
                    .username("user")
                    .password("{noop}user123")  // Senha para o usuário comum
                    .roles("USER")  // O usuário tem o papel de USER
                    .build();
        } else {
            throw new UsernameNotFoundException("Usuário não encontrado: " + username);
        }
    }
}
