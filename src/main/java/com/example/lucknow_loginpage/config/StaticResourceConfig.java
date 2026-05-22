package com.example.lucknow_loginpage.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class StaticResourceConfig implements WebMvcConfigurer {

	@Value("${file.upload-dir}")
	private String uploadDir;

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {

		// Tubewell Images
		registry.addResourceHandler("/tubewell-images/**")
		.addResourceLocations("file:C:/uploads/tubewell/");
		
		// OHT Images
		registry.addResourceHandler("/oht-images/**")
		.addResourceLocations("file:C:/uploads/oht/");
        
		// CWR Images
		registry.addResourceHandler("/cwr-images/**")
		.addResourceLocations("file:C:/uploads/cwr/");
	}
}
