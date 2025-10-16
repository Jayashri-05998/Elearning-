package com.elearning1.elearning_backend1.config; // ⬅️ MAKE SURE YOUR PACKAGE NAME IS THIS!

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WenConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // This applies the CORS rule to all API endpoints starting with /api/
        registry.addMapping("/api/**")

                // This is the CRITICAL fix: It explicitly allows the origin of your
                // Live Server (http://127.0.0.1:5500) to communicate with your backend (8080).
                .allowedOrigins("http://127.0.0.1:5500", "http://localhost:8080", "null")

                // Allow the methods your frontend uses (GET, POST, etc.)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(false);
    }
}
