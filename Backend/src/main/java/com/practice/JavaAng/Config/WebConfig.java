package com.practice.JavaAng.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig {

    @Bean
    public WebMvcConfigurer coreConfigurer()
    {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:4200")
                        .allowedMethods("GET","PUT","DELETE","OPTIONS")
                        .allowedHeaders("*")//When Angular sends a request, it includes "Headers" (metadata like content-type).
                        .allowCredentials(true);//If you later add Cookies or Logins, this allows the browser to send those security "ID cards" along with the request.
            }
        };
    }
}
