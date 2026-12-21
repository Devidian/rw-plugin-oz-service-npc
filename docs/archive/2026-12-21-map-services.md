# M7.1 Service NPC map layer

- [x] Optional service-npc:services layer with live NPC position, role and owner. Use manager permissions for account reads. No remote service or job actions.
- [x] Filter by exploration policy before grouping Service NPCs in Map.
- [x] Java 25 packaging, 12 Service NPC tests and 47 Map tests, optional Map smoke, entry point and CodeMap checks.
- [x] Development upload. Roll back via Tools using both backups in local.res/oz-map-m7npc-20261221/previous.
- [x] Player accepted M7.1 on Development. Individual permission combinations were not separately reported.
- [ ] Publish the Tools bridge and align CI and Maven pins before public release. Development builds use local Tools 0.41.0.
