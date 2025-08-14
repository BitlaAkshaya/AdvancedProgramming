package model;

public class Admin extends User {
    public Admin(String id, String name, String email, String password) {
        super(id, name, email, password);
    }

    @Override
    public void viewDashboard() {
        System.out.println("===== Admin Dashboard =====");
        System.out.println("1. View All Jobs");
        System.out.println("2. Assign Job to Technician");
        System.out.println("3. Add Supplier");
        System.out.println("4. Remove Supplier");
        System.out.println("5. View Suppliers");
        System.out.println("6. Logout");
    }
}