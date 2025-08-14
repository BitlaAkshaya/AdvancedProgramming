package model;

public class Customer extends User {
    public Customer(String id, String name, String email, String password) {
        super(id, name, email, password);
    }

    @Override
    public void viewDashboard() {
        System.out.println("===== Customer Dashboard =====");
        System.out.println("1. Add Equipment");
        System.out.println("2. Book Repair");
        System.out.println("3. View My Jobs");
        System.out.println("4. Logout");
    }
}