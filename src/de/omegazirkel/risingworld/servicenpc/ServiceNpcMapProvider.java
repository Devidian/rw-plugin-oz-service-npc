package de.omegazirkel.risingworld.servicenpc;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import de.omegazirkel.risingworld.ServiceNpcPlugin;
import de.omegazirkel.risingworld.tools.I18n;
import de.omegazirkel.risingworld.tools.bridge.MapLayers;
import de.omegazirkel.risingworld.tools.bridge.MapLayers.*;
import de.omegazirkel.risingworld.tools.bridge.WalletBridge;
import net.risingworld.api.World;
import net.risingworld.api.objects.Player;

/** Read-only snapshot for one viewer, with no job data or remote service actions. */
public final class ServiceNpcMapProvider implements Provider {
    private static final String LAYER = "services";
    private final ServiceNpcManager manager;
    private final I18n translations;
    private final WalletBridge wallet;

    private ServiceNpcMapProvider(ServiceNpcPlugin plugin, ServiceNpcManager manager, I18n translations) {
        this.manager = manager;
        this.translations = translations;
        wallet = new WalletBridge(plugin);
    }

    static AutoCloseable register(ServiceNpcPlugin plugin, ServiceNpcManager manager, I18n translations) {
        return MapLayers.register(plugin, "service-npc", new ServiceNpcMapProvider(plugin, manager, translations));
    }

    @Override public List<Layer> layers(Player viewer) {
        return List.of(new Layer(LAYER, translations.get("tc.service.map.layer", viewer), Visibility.ALWAYS_VISIBLE));
    }

    @Override public List<Element> elements(Player viewer, String layer, Viewport view) {
        if (viewer == null || !LAYER.equals(layer)) return List.of();
        List<Element> result = new ArrayList<>();
        Function<String, String> label = key -> translations.get("tc.service." + key, viewer);
        for (ServiceNpc endpoint : manager.endpoints()) {
            var npc = World.getNpc(endpoint.npcId());
            if (npc == null || npc.isDead()) continue;
            var position = npc.getPosition();
            if (position == null || !inside(view, position.x, position.z)) continue;
            String text = tooltip(endpoint, manager.factionName(endpoint), manager.canManage(viewer, endpoint),
                    label, account -> balance(account, endpoint.currency()));
            result.add(new Element("service-" + endpoint.npcId(), new Point(position.x, position.z),
                    0xC68AFFFF, null, text, false));
        }
        return result;
    }

    private String balance(String account, String assignment) {
        if (account == null || account.isBlank()) return null;
        String currency = wallet.resolveCurrency(assignment);
        if (currency == null || currency.isBlank()) return null;
        return wallet.systemAccountBalances(account).stream()
                .filter(b -> currency.equalsIgnoreCase(b.currencyIdentifier()))
                .map(b -> b.balance() + " " + clean(currency)).findFirst().orElse(null);
    }

    static boolean inside(Viewport view, double x, double z) {
        return x >= view.minX() && x < view.maxX() && z >= view.minZ() && z < view.maxZ();
    }

    static String tooltip(ServiceNpc npc, String faction, boolean canManage, Function<String, String> label,
            Function<String, String> balance) {
        String owner = npc.factionId() <= 0 ? "System" : faction == null ? label.apply("map.faction") : clean(faction);
        String text = clean(npc.name()) + " · " + label.apply("ui.identity." + npc.type().key())
                + "\n" + label.apply("map.owner") + ": " + owner;
        if (!canManage) return text;
        String amount = balance.apply(npc.accountId());
        return amount == null ? text : text + "\n" + label.apply("map.balance") + ": " + amount;
    }

    private static String clean(String value) {
        return value.replaceAll("[<>\\p{Cntrl}]", " ").trim();
    }
}
