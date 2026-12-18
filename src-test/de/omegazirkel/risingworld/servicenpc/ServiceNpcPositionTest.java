package de.omegazirkel.risingworld.servicenpc;

import static org.junit.Assert.assertEquals;

import java.sql.DriverManager;

import org.junit.Test;

public class ServiceNpcPositionTest {
    @Test
    public void sqlitePreservesSubBlockPositionsAtLargeCoordinates() throws Exception {
        try (var connection = DriverManager.getConnection("jdbc:sqlite::memory:")) {
            var repository = new ServiceNpcRepository(connection);
            repository.initialize();
            var npc = new ServiceNpc(42, ServiceType.RESTORER, "Restorer", true,
                    33_554_432.125, 32.25, -33_554_432.5, 0, 0, 0, 1, "account", "");
            repository.save(npc);
            var stored = new ServiceNpcRepository(connection).find(42).orElseThrow();
            assertEquals(npc, stored);
        }
    }
}
