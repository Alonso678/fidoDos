package com.adip.fido2.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

//    @Override
//    protected void configure(HttpSecurity http) throws Exception {
//        http
//            .csrf().disable()
//            .authorizeRequests()
//                .antMatchers("/", "/login", "/register", "/js/**", "/webauthn/**").permitAll()
//                .anyRequest().authenticated()
//            .and()
//            .formLogin()
//                .loginPage("/login")
//                .permitAll()
//            .and()
//            .logout()
//                .logoutSuccessUrl("/")
//                .permitAll();
//    }
	@Override
	protected void configure(HttpSecurity http) throws Exception {
	    http.csrf().disable() // Importante para pruebas de registro
	        .authorizeRequests()
	        .antMatchers("/", "/register", "/js/**").permitAll() // Permite acceso libre
	        .anyRequest().authenticated();
	}
}