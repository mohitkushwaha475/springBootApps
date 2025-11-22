package com.mohit.springsecuirityBasicAuth.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class webConfig implements WebMvcConfigurer{
	
	public void addViewControllers(ViewControllerRegistry registry) {
		registry.addViewController("/greet").setViewName("/greet");
		registry.addViewController("/").setViewName("/welcome");
		registry.addViewController("/login").setViewName("/login");

	}

}
