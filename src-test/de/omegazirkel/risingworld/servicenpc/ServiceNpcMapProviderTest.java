package de.omegazirkel.risingworld.servicenpc;

import static org.junit.Assert.*;
import org.junit.Test;
import de.omegazirkel.risingworld.tools.bridge.MapLayers.Viewport;

public class ServiceNpcMapProviderTest {
    private ServiceNpc npc(ServiceType type, int faction) {
        return new ServiceNpc(42, type, "<Ada>\n", false, 0, 0, 0, 0, 0, 0, 1, "secret", "", faction);
    }

    @Test public void visitorSeesRoleAndOwnerWithoutWalletRead() {
        var npc = npc(ServiceType.AUGMENTER, 3);
        assertEquals("Ada · ui.identity.augmenter\nmap.owner: Team",
                ServiceNpcMapProvider.tooltip(npc, "<Team>", false, k -> k, account -> {
                    throw new AssertionError("Unauthorized balance read");
                }));
        assertEquals("Ada · ui.identity.augmenter\nmap.owner: map.faction",
                ServiceNpcMapProvider.tooltip(npc, null, true, k -> k, account -> null));
    }

    @Test public void managerSeesConfirmedZero() {
        assertEquals("Ada · ui.identity.restorer\nmap.owner: System\nmap.balance: 0 OZ",
                ServiceNpcMapProvider.tooltip(npc(ServiceType.RESTORER, 0), null, true, k -> k, account -> {
                    assertEquals("secret", account);
                    return "0 OZ";
                }));
    }

    @Test public void viewportExcludesOppositeEdges() {
        var view = new Viewport(-5, -10, 5, 10, 1);
        assertTrue(ServiceNpcMapProvider.inside(view, -5, -10));
        assertFalse(ServiceNpcMapProvider.inside(view, 5, 0));
        assertFalse(ServiceNpcMapProvider.inside(view, 0, 10));
    }
}
