package org.example.configs.database;

import org.example.entities.*;
import org.example.persistence.CpfConverter;
import org.example.persistence.EmailConverter;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.flywaydb.core.Flyway;

/** Runs database migrations and opens Hibernate using the same connection settings. */
public final class DatabaseBootstrap {
    private DatabaseBootstrap() {}

    public static SessionFactory start() {
        Flyway.configure()
                .dataSource(ApplicationProperties.jdbcUrl(), ApplicationProperties.databaseUser(),
                        ApplicationProperties.databasePassword())
                .locations("classpath:db/migration")
                .load()
                .migrate();

        return new Configuration()
                .addAnnotatedClass(Tutor.class)
                .addAnnotatedClass(Pet.class)
                .addAnnotatedClass(Servico.class)
                .addAnnotatedClass(Recinto.class)
                .addAnnotatedClass(Veterinario.class)
                .addAnnotatedClass(Agendamento.class)
                .addAttributeConverter(CpfConverter.class)
                .addAttributeConverter(EmailConverter.class)
                .setProperty("hibernate.connection.driver_class", "org.postgresql.Driver")
                .setProperty("hibernate.connection.url", ApplicationProperties.jdbcUrl())
                .setProperty("hibernate.connection.username", ApplicationProperties.databaseUser())
                .setProperty("hibernate.connection.password", ApplicationProperties.databasePassword())
                .setProperty("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect")
                .setProperty("hibernate.hbm2ddl.auto", "validate")
                .buildSessionFactory();
    }
}
