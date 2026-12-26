# History / Changelog / Commitlog

<https://www.conventionalcommits.org/en/v1.0.0/>

## Unreleased

## [0.9.0] - 2026-12-26

- Add per-NPC currency selection and localized, flush order log headers.

## [0.8.0] - 2026-12-22

Find Restorers and Augmenters on OZ Map. Hover to see the owner and role. Viewing balances requires management rights.

Requires Rising World 0.9.4.5 and OZ Tools 0.42.0 or later. OZ Map is optional.

## [0.7.0] - 2026-12-18

- Service NPC positions retain greater precision far from the world origin, including after restarts and when teleporting to an NPC.
- ServiceNpc coordinate accessors now return double. Rebuild direct Java consumers. Existing SQLite REAL columns are retained.
- Requires Rising World 0.9.4.5 and OZ Tools 0.37.0.

## [0.6.4] - 2026-12-13 | Plugin compatibility

- Prevent class collisions with the Maven template and keep Service NPC settings in their own package.

## [0.6.3] - 2026-12-04 | Localized action tooltips

- Add German and English tooltips for Service NPC management actions.

## [0.6.2] - 2026-12-01 | Rising World 0.9.4 compatibility

- Update compatibility for Rising World 0.9.4.


## [0.6.1] - 2026-11-29 | Faction affiliation in service dialogs

- Show the current faction name in the service dialog of faction-owned craftsmen.

## [0.6.0] - 2026-11-28 | OZ Events integration

- Confirmed restoration and augmentation completions can be recorded in OZ Events. Each event type has a separate administrator control, enabled by default.
- Requires OZ Tools 0.31.0 or later. OZ Events is optional.

## [0.5.2] - 2026-11-27 | OZ Service NPC item custody and reload

- Augmenter intake records which items were removed and which payment effects succeeded. Jobs with uncertain custody or payment remain pending for review while confirmed items can be recovered through Mail.
- The Service NPC menu and settings registrations are removed when the plugin is disabled or reloaded.
- Preserve unresolved jobs and matching Wallet and Mail records when reviewing rollback.

Requires OZ Tools 0.30.0.

## [0.5.0] - 2026-10-15 | Clothing controls and more augmentable tools

- Service NPC settings now offer random catalog clothing and a copy of the player's worn clothing for authorized global and faction managers. Serialized clothing persists in the existing outfit field. The augmenter also accepts the explicitly listed axes, knives, hammers, scythes, sickles, chainsaw, and mining drill.

## [0.4.2] - 2026-10-15 | Discord event threads

- ui: add localized Restorer and Augmenter Discord thread-topic settings next to their channel settings.

## [0.4.1] - 2026-10-14 | Native dissolution confirmation

- fix: confirm dissolution from an NPC's own settings with a native dialog and explain global versus faction account handling.

## [0.4.0] - 2026-10-13 | Service NPC management

- feat: add a management overlay for global and faction service NPCs, with native action dialogs.
- feat: let faction leaders and officers create NPCs within license limits using the faction account.
- ui: render management and row-action icons as images in both styles, avoiding unsupported font glyphs.

## [0.3.1] - 2026-10-08 | Localized material confirmation

- fix: localize Augmenter material names in the confirmation dialog using the player's game language.
- build: compile with Java 25 and refresh the bundled Rising World PluginAPI 0.9.3.2 JAR.

## [0.3.0] - 2026-09-30 | Player shortcut visibility

- change: add a per-player Service NPC shortcut visibility setting.

## [0.2.1] - 2026-09-25 | Localized item modifiers

- fix: display game-localized item modifier names in Augmenter cards and confirmation.

## [0.2.0] - 2026-09-23 | JSON-only settings runtime

- change: use world-scoped JSON settings only; transfer legacy Properties values manually.

## [0.1.0] - 2026-09-23 | First public release

- feat: publish the persistent Restorer and Augmenter NPC endpoints with
  world-local name, outfit and augmentation catalogues.
- feat: add the shared Info / Status panel to the Service NPC radial menu while
  keeping creation actions administrator-only.
- build: align the PluginAPI and OZ Tools baselines and distribute JSON-only
  settings and translations while preserving legacy-runtime migration backups.

## [0.0.3] - 2026-09-05 | PluginAPI compatibility

- build: update the bundled PluginAPI and Tools baseline for newly created plugins.

## [0.0.2] - 2026-08-05 | Template runtime baseline

- change: provide the synchronized optional Discord bridge with configured bot-language lookup
- refactor: make the plugin entry class a thin, sole Rising World event listener
  and delegate template runtime and event workflows to thematic classes
- docs: require new plugins to adapt and retain the template baseline, including
  the supplied `PluginSettings` configuration structure

## [0.0.1] - 2026-07-21

- change: rename template and shared menu icon keys to their final semantic names
- feat: adopt Plan 04 shortcut visibility and runtime standard conventions
- build: update the OZTools baseline dependency and CI checkout reference to `0.21.0`
- build: update the OZ Tools baseline dependency to `0.23.1`

- feat: add canonical optional WalletBridge scaffold and shared Info/Status radial-menu action
- refactor: route the template status command to the shared Tools Info/Status panel
- feat: scaffold shared Tools UI, indicator, info/status, grouped settings, and logger conventions
- refactor: remove feature-plugin integration helper stubs from the generic template baseline
- build: align template Tools dependency with 0.18.0 shared settings baseline
- feat: add admin-only `PluginSettings` metadata registration example
- feat: default `reloadOnChange` to true in template settings
- docs: add synchronized portfolio `DESIGN.md` baseline
- fix: restore colored one-line plugin welcome message
- docs: standardize agent prompts, PR checklist, and runtime smoke-test guidance
- build: add API verification helper and stricter CI/release validation flow
- build: package only `README.md` and `HISTORY.md` into release artifacts
