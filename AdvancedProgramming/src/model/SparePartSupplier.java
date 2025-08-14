package model;

public class SparePartSupplier {
    private String supplierId;
    private String name;
    private String location;

    public SparePartSupplier(String supplierId, String name, String location) {
        this.supplierId = supplierId;
        this.name = name;
        this.location = location;
    }

    public String getSupplierId() { return supplierId; }
    public String getName() { return name; }
    public String getLocation() { return location; }
}