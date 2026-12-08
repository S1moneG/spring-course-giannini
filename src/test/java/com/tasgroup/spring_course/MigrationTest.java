package com.tasgroup.spring_course;

import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MigrationTest extends AbstractIntegrationTest{

    @Test
    void testFlywayMigration() {
        Flyway flyway = Flyway.configure()
                .dataSource(
                        postgres.getJdbcUrl(),
                        postgres.getUsername(),
                        postgres.getPassword()
                )
                .locations("classpath:db/migration")
                .load();

        var result = flyway.migrate();

        assertDoesNotThrow(flyway::validate);

        // Verifica che almeno una migration sia stata eseguita
        assertTrue(result.migrationsExecuted > 0);
    }
}
