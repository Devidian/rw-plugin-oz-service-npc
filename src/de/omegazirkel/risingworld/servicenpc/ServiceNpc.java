package de.omegazirkel.risingworld.servicenpc;

public record ServiceNpc(long npcId, ServiceType type, String name, boolean male, double x, double y, double z,
        float rx, float ry, float rz, float rw, String accountId, String outfit, int factionId, String currency) {
    public ServiceNpc(long npcId, ServiceType type, String name, boolean male, double x, double y, double z,
            float rx, float ry, float rz, float rw, String accountId, String outfit, int factionId) {
        this(npcId, type, name, male, x, y, z, rx, ry, rz, rw, accountId, outfit, factionId, "");
    }
    public ServiceNpc(long npcId, ServiceType type, String name, boolean male, double x, double y, double z,
            float rx, float ry, float rz, float rw, String accountId, String outfit) {
        this(npcId, type, name, male, x, y, z, rx, ry, rz, rw, accountId, outfit, 0);
    }
}
