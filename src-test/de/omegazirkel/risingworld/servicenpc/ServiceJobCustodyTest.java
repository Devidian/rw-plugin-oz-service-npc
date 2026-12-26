package de.omegazirkel.risingworld.servicenpc;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.sql.DriverManager;

import org.junit.Test;

public class ServiceJobCustodyTest {
    @Test public void onlyConfirmedOpenJobCanBeCompleted() {
        assertFalse(job("PREPARING").open());
        assertFalse(job("REFUND_PENDING").open());
        assertFalse(job("RECONCILE_REQUIRED").open());
        assertTrue(job("OPEN").open());
    }

    @Test public void completionTransitionCanOnlyBeClaimedOnce() throws Exception {
        try (var connection = DriverManager.getConnection("jdbc:sqlite::memory:")) {
            var repository = new ServiceNpcRepository(connection);
            repository.initialize();
            repository.saveJob(job("PREPARING"));
            assertFalse(repository.completeOpenJob("job"));
            assertEquals("PREPARING", repository.job("job").orElseThrow().status());

            repository.updateJobStatus("job", "OPEN");
            assertTrue(repository.completeOpenJob("job"));
            assertFalse(repository.completeOpenJob("job"));
            assertEquals("COMPLETED", repository.job("job").orElseThrow().status());
        }
    }

    @Test
    public void changingNpcCurrencyPreservesOpenJobAfterReopening() throws Exception {
        try (var connection = DriverManager.getConnection("jdbc:sqlite::memory:")) {
            var repository = new ServiceNpcRepository(connection);
            repository.initialize();
            var npc = new ServiceNpc(1, ServiceType.AUGMENTER, "Smith", true,
                    0, 0, 0, 0, 0, 0, 1, "account", "");
            repository.save(npc);
            assertEquals("", repository.find(1).orElseThrow().currency());
            repository.saveJob(job("OPEN"));
            assertTrue(repository.setCurrency(1, "OZGC"));
            var reopened = new ServiceNpcRepository(connection);
            reopened.initialize();
            assertEquals("OZGC", reopened.find(1).orElseThrow().currency());
            assertEquals("coins", reopened.job("job").orElseThrow().currency());
            assertFalse(reopened.setCurrency(99, "OZSC"));
        }
    }

    private static ServiceJob job(String status) {
        return new ServiceJob("job", 1, 2, "player", ServiceType.AUGMENTER, 0, 0, status, "en",
                "axe", 0, 10, (short) 0, "", "", 0, 3, "coins", "correlation");
    }
}
