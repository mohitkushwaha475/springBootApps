package com.mohit.springsecuirityBasicAuth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;

import static org.springframework.security.config.Customizer.withDefaults;

import javax.sql.DataSource;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class webSecuirity {

	 @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		 http
	        .csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/", "/index", "/signin", "/login").permitAll()
	            .anyRequest().authenticated()
	        )
	        .formLogin(form -> form.loginPage("/login")
	        		.defaultSuccessUrl("/greet", true)  // FIXED
	            .permitAll()
	        )
	        .logout(logout -> logout
	            .permitAll()
	        );

	    return http.build();
	    }
	 
	 

	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }

	    @Bean
	    public UserDetailsService userDetailsService(DataSource ds) {

	        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(ds);

	        jdbcUserDetailsManager.setUsersByUsernameQuery(
	                "select uname, password, enabled from users where uname=?");

	        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery(
	                "select uname, role from users where uname=?");

	        return jdbcUserDetailsManager;
	    }

	    @Bean
	    public AuthenticationManager authenticationManager(
	            AuthenticationConfiguration config) throws Exception {
	        return config.getAuthenticationManager();
	    }
}
