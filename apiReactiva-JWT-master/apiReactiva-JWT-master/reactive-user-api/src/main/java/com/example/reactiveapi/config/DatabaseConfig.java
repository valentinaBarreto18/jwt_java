package com.example.reactiveapi.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@Configuration
@EnableR2dbcRepositories(basePackages = "com.example.reactiveapi.repository")
public class DatabaseConfig {
    // Configuración adicional de R2DBC si es necesaria
}