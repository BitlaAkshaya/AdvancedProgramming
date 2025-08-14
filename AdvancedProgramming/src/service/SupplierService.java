package service;

import model.SparePartSupplier;
import java.util.*;

public class SupplierService {
    private List<SparePartSupplier> suppliers = new ArrayList<>();

    public void addSupplier(SparePartSupplier supplier) {
        suppliers.add(supplier);
        System.out.println("✅ Supplier added: " + supplier.getName());
    }

    public void removeSupplier(String supplierId) {
        suppliers.removeIf(s -> s.getSupplierId().equals(supplierId));
        System.out.println("❌ Supplier removed: " + supplierId);
    }

    public List<SparePartSupplier> listSuppliers() {
        return suppliers;
    }
}
