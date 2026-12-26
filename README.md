# OZ Service NPC

Requires Rising World 0.9.4.5 and OZ Tools 0.45.0. Service NPC positions retain greater precision far from the world origin, including after restarts and when teleporting to an NPC.

**Build baseline:** JDK 25 (`--release 25`) and the bundled Rising World PluginAPI 0.9.4.5 JAR.

Players can hide the Service NPC shortcut in the plugin settings. It remains visible by default.

Persistent Restorer and Augmenter NPC endpoints for Rising World. The plugin is a standalone adaptation of `rw-plugin-maven-template` and depends at runtime on OZ Tools, OZ Wallet and OZ Mail.

The **Event logs** admin group controls restoration and augmentation completion reports separately. Both switches default to on, including in existing worlds. A report is sent through OZ Tools to the optional OZ Events provider after confirmed Mail delivery and the persisted job completion. Former Discord channel and thread settings are ignored.

The Augmenter displays modifier and required material names in the player's game language.

The radial menu provides a management overlay with Restorer and Augmenter tabs. Administrators see global and faction NPCs; faction leaders and officers see and manage their own faction NPCs. Their creation is limited by faction Service NPC licenses, and all faction NPCs use the faction account. Dissolving one never settles or archives that shared account. The service dialog displays the current faction name from OZ Factions.
The management overlay and an NPC's own settings use native confirmation dialogs before dissolution; declining leaves the NPC unchanged.

## Administration

`/osn create restorer male`, `/osn create restorer female`, `/osn create augmenter male`, and `/osn create augmenter female` create endpoints at the administrator position. `/osn move <npc-id>`, `/osn rename <npc-id> <name>`, and `/osn dissolve <npc-id>` manage them. Dissolve refuses open jobs and settles positive Wallet balances to the world account before account archival.

## World-local service catalogs

On first startup the packaged defaults are copied once next to the plugin JAR.
They are safe for administrators to edit and are retained during updates:

- `names.<world>.json` contains the male and female NPC name pools.
- `outfits.<world>.json` contains named clothing-definition arrays; the supplied sets include medieval, modern and hat variants.
- `augmentation.<world>.json` defines ordered modifier pools. Level `0` is the source/reference pool; an item always advances to the next higher enabled level and receives a random modifier from that level's array. Additional intermediate levels can therefore be added without code changes.

Use `reloadplugins` after changing one of these catalogs. Do not edit the packaged `*.default.json` files: they are only templates for a world file that does not exist yet.

## Runtime ownership

[ServiceNpcPlugin](src/de/omegazirkel/risingworld/ServiceNpcPlugin.java) is the sole entry point.
[ServiceNpcRuntime](src/de/omegazirkel/risingworld/servicenpc/ServiceNpcRuntime.java)
owns the menu, status, settings registrations and event dispatch. The adapted
[PluginSettings](src/de/omegazirkel/risingworld/servicenpc/PluginSettings.java)
retains the world JSON files, admin metadata and event configuration.
Service jobs use the shared Tools bridges directly.

The unused example entry, handlers, placeholder UI and bridge subclasses were
removed because their class names collided with the standalone Maven template
in Rising World's shared loader. Service NPC has no Discord integration or
example player data panel. No world data or settings migration is required.

## Shared Tools conventions

- Event architecture: the entry class is the only
  `net.risingworld.api.events.Listener` and the only target of
  `registerEventListener(...)`. Keep event methods as thin dispatchers and put
  their logic in thematic handler/service classes; do not register secondary
  Rising World listeners.

- UI entrypoints: use `InventoryOverlayButtons` for compact inventory actions and
  `PluginMenuManager` for the `/ozt` main plugin menu. Register
  `PluginShortcutVisibility` with a default-visible per-player predicate when a
  plugin lets players hide shared shortcuts.
- Indicators: use `SharedIndicators` for reusable HUD indicator slots. Return an
  `AssetManager` icon key from the provider, not a file path.
- Info/status: expose player-facing RichText through `PluginInfoStatusProvider`
  and open it with `PluginInfoStatusProviders.show(player, pluginName)` from
  plugin-owned buttons, menu items, or commands when appropriate. Use the shared
  `info-status` icon key for radial Info/Status buttons.
- Wallet: use the shared Tools `WalletBridge` for optional economy
  integrations. Keep feature-specific spending and fulfillment rules inside the
  Service NPC plugin, and disable economy features when Wallet is unavailable.
- Settings: register admin metadata through `PlayerPluginSettingsOverlay`; use
  `AdminSettingsEntry.group(...)` for sections and `AdminSettingsType.INTEGER`
  for numeric settings so Tools can apply shared numeric input filtering.
- i18n: load the plugin i18n instance once during `onEnable()` with
  `I18n.getInstance(this)`. Other classes may use `I18n.getInstance(pluginName)`
  after enable.
- Persistence: use `SQLiteConnectionFactory.open(this)` and repository-local
  stores for runtime data. Do not use the deprecated Tools `SQLite` class in new
  plugins.
- Escape behavior: rely on explicit close controls until the Rising World API
  provides its planned custom-overlay Escape layer.
- Common UI helpers and runtime watchers should use Tools contracts instead of
  duplicating helper code in feature plugins.

## Contributor Workflow

- Review `AGENTS.md`, `PLANS.md`, `.codex/agents.toml`, and `.codex/skills/` before making structural changes.
- Verify Rising World API usage with `scripts/verify-plugin-api.sh` when adding or changing API calls.
- Run `mvn -B -DskipTests package` and `mvn -B test` before release-facing changes are merged.
- Use `RUNTIME_TESTING.md` and `scripts/docker-runtime-smoke.sh <PluginFolderName>` for runtime smoke tests when behavior changes need server validation.
- Keep `README.md` and `HISTORY.md` current and use Conventional Commit titles for commits and PRs.

## JSON-only distribution

Settings defaults (`settings.default.json`) and translations (`i18n/*.json`)
are shipped only as JSON. Legacy default and translation `.properties` files
are no longer included. Runtime settings remain world-scoped as
`settings.<world>.json`; migration of an existing `settings.properties` and
its backup remains supported. Updating the package does not delete old files
already present on the server. Use `mvn clean package` for a fresh local
package; ZIP assembly also excludes stale legacy settings and translations.

## Backlog update (2026-10-15)

Service NPC settings now offer random catalog clothing and a copy of the player's worn clothing for authorized global and faction managers. Serialized clothing persists in the existing outfit field. The augmenter also accepts the explicitly listed axes, knives, hammers, scythes, sickles, chainsaw, and mining drill.

## Maintenance

Augmenter intake journals per-slot custody, payment and refund progress. Ambiguous jobs require operator review before delivery.

## Optional OZ Map integration

Enable Service NPCs (service-npc:services) to locate Restorers and Augmenters. The layer includes unexplored terrain unless the map administrator restricts it. Hover for name, role and owner. Only viewers who can manage the NPC see the available Wallet balance in the NPC’s effective currency. Faction NPCs share their faction account. Services still require visiting the NPC.

## Currency selection

Administrators can select a currency in each NPC's Settings. An empty assignment follows Wallet's current default. A quote expires if its effective currency changes before confirmation. Accepted orders keep their stored code and refunds use the original transfer correlation. Install updated OZ Tools and Wallet before Service NPC.
