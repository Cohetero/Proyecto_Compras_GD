package com.mx.Compras.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.mx.Compras.service.UserDetailsServiceSeguridad;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)throws Exception{
		return httpSecurity
				.csrf(csrf -> csrf.disable())
				.httpBasic(Customizer.withDefaults())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(
						http -> {
							http.requestMatchers(HttpMethod.POST,"/auth/login").permitAll();
							http.requestMatchers(HttpMethod.GET,"/compras/listar").permitAll();
							http.requestMatchers(HttpMethod.GET,"/compras/buscar").permitAll();
							http.requestMatchers(HttpMethod.POST,"/compras/guardar").hasAnyRole("ADMIN");
							http.requestMatchers(HttpMethod.PUT,"/compras/editar").hasAnyRole("ADMIN");
							http.requestMatchers(HttpMethod.DELETE,"compras/eliminar").hasAnyRole("ADMIN");
						}
				)
				.build();
				
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)throws Exception{
		return authenticationConfiguration.getAuthenticationManager();
	}
	
	@Bean
	public AuthenticationProvider authenticationProvider(UserDetailsServiceSeguridad userDetailServiceSeguridad) throws Exception{
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailServiceSeguridad);
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
