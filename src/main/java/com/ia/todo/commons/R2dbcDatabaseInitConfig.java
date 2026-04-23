package com.ia.todo.commons;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ResourceLoader;
import org.springframework.r2dbc.connection.init.ConnectionFactoryInitializer;
import org.springframework.r2dbc.connection.init.ResourceDatabasePopulator;

import io.r2dbc.spi.ConnectionFactory;

@Configuration
public class R2dbcDatabaseInitConfig {

	@Bean
	ConnectionFactoryInitializer connectionFactoryInitializer(
			ConnectionFactory connectionFactory,
			ResourceLoader resourceLoader,
			@Value("${spring.sql.init.mode:always}") String initMode,
			@Value("${spring.sql.init.schema-locations:classpath:querysql.sql}") String schemaLocations
	) {
		ConnectionFactoryInitializer initializer = new ConnectionFactoryInitializer();
		initializer.setConnectionFactory(connectionFactory);

		if (!"always".equalsIgnoreCase(initMode)) {
			return initializer;
		}

		ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
		Arrays.stream(schemaLocations.split(","))
				.map(String::trim)
				.filter(s -> !s.isBlank())
				.map(resourceLoader::getResource)
				.forEach(populator::addScript);

		initializer.setDatabasePopulator(populator);
		return initializer;
	}
}
