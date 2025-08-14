package model;

public class Equipment {
    private String equipmentId;
    private String description;
    private String customerId;

    public Equipment(String equipmentId, String description, String customerId) {
        this.equipmentId = equipmentId;
        this.description = description;
        this.customerId = customerId;
    }

    public String getEquipmentId() { return equipmentId; }
    public String getDescription() { return description; }
    public String getCustomerId() { return customerId; }
}