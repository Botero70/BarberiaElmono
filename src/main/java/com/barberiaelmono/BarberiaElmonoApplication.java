package com.barberiaelmono;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class BarberiaElmonoApplication {

    public static void main(String[] args) {
        SpringApplication.run(BarberiaElmonoApplication.class, args);
    }

    /**
     * Inspecciona los beans registrados en el contexto de Spring Boot.
     * Útil para validar que los componentes personalizados están siendo detectados correctamente.
     */
    @Bean
    public CommandLineRunner inspectBeans(ApplicationContext ctx) {
        return args -> {
            System.out.println("📦 Beans registrados en el contexto de Spring:");
            String[] beanNames = ctx.getBeanDefinitionNames();
            Arrays.sort(beanNames);
            for (String beanName : beanNames) {
                if (beanName.startsWith("com.barberiaelmono")) {
                    System.out.println("🔹 " + beanName);
                }
            }
        };
    }
} 