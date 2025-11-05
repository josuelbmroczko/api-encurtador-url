package com.encurtador.api_encurtador_url;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class ApiEncurtadorUrlApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(ApiEncurtadorUrlApplication.class, args);
	}

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(ApiEncurtadorUrlApplication.class);
    }
}
