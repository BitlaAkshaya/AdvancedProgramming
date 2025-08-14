package model;

public class Technician extends User {
    public Technician(String id, String name, String email, String password) {
        super(id, name, email, password);
    }

    @Override
    public void viewDashboard() {
        System.out.println("===== Technician Dashboard =====");
        System.out.println("1. View Assigned Jobs");
        System.out.println("2. Update Job Cost & Status");
        System.out.println("3. Complete Job");
        System.out.println("4. Logout");
    }
}
