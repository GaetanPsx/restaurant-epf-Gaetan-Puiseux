package fr.epf.restaurant.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;


@Configuration
@ComponentScan(basePackages = {"fr.epf.restaurant.dao", "fr.epf.restaurant.service"})
@Import(DatabaseConfig.class)
public class AppConfig {
}
