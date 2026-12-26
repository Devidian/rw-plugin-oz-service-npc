# NPC management and UI
<!-- codemap-id: rw-plugin-oz-service-npc/npcs -->

## Responsibility

Manage service NPCs, faction access, configuration and interaction.

## Source and tests

- [`ServiceNpcManager`](../../src/de/omegazirkel/risingworld/servicenpc/ServiceNpcManager.java) — NPC management, faction permissions and administrator-only currency assignments.
- [`ServiceNpcRuntime`](../../src/de/omegazirkel/risingworld/servicenpc/ServiceNpcRuntime.java) — lifecycle wiring.
- [`ServiceNpcEventHandler`](../../src/de/omegazirkel/risingworld/servicenpc/ServiceNpcEventHandler.java) — command and NPC event handling.
- [`ServiceNpcOverlay`](../../src/de/omegazirkel/risingworld/servicenpc/ServiceNpcOverlay.java) — service UI.
- [ServiceNpcMapProvider](../../src/de/omegazirkel/risingworld/servicenpc/ServiceNpcMapProvider.java) supplies live markers via Tools MapLayers. [Tests](../../src-test/de/omegazirkel/risingworld/servicenpc/ServiceNpcMapProviderTest.java) cover role, account visibility and viewport bounds.
- [Repository index](../README.md) and [settings defaults](../../src/settings.default.json).

## Dependencies

- `rw-plugin-oz-wallet/ledger` — administrator currency selector via Tools WalletBridge. [Integration source](../../src/de/omegazirkel/risingworld/servicenpc/ServiceNpcOverlay.java)
- `rw-plugin-oz-player-factions/factions` — optional faction membership and permissions via Tools FactionBridge. The service dialog resolves the current faction name through the Player Factions facade. [Integration source](../../src/de/omegazirkel/risingworld/servicenpc/ServiceNpcManager.java)
