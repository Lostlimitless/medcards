package com.medical.system.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.medical.system.repositories")
@EnableTransactionManagement
public class DatabaseConfig {
    // Конфигурация базы данных автоматически настраивается через application.properties
}