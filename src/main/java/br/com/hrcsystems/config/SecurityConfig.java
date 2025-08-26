package br.com.hrcsystems.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable() // Desabilita a proteção CSRF, se necessário
            .authorizeRequests()
                .antMatchers("/**").permitAll() // Libera acesso a todas as páginas
                .anyRequest().permitAll()
            .and()
            .formLogin()
                .loginPage("/login") // Página de login personalizada
                .loginProcessingUrl("/login") // URL de processamento do login
                .defaultSuccessUrl("/home", true) // Redireciona para /home após login bem-sucedido
                .permitAll()
            .and()
            .logout().permitAll(); // Permite logout sem restrições

        return http.build();
    }
}
