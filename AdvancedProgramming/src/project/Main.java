package project;

import model.*;
import exceptions.*;
import service.*;
import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static long custIdCounter = 1, techIdCounter = 1, adminIdCounter = 1;

    // Simulated database
    private static Map<String, User> users = new HashMap<>();
    private static RepairService repairService = new RepairService();
    private static SupplierService supplierService = new SupplierService();
    private static NotificationService notificationService = new NotificationService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n==== LMP Technologies Repair System ====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1": createAccount(); break;
                    case "2": login(); break;
                    case "3": System.exit(0);
                    default: throw new InvalidInputException("Invalid menu choice!");
                }
            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void createAccount() throws InvalidInputException {
    		System.out.println("Select role: 1. Admin  2. Technician  3. Customer \n(Enter other keys to cancel)");
            String roleChoice = scanner.nextLine();
            if(!roleChoice.equals("1") && !roleChoice.equals("2") && !roleChoice.equals("3"))
            {
            	System.out.println("Operation Cancelled!");
            	return;
            }
        	System.out.println("\n--- Create Account ---");
        	System.out.print("Enter name: ");
        	String name = scanner.nextLine();
        	System.out.print("Enter email: ");
        	String email = scanner.nextLine();
        	System.out.print("Enter password: ");
        	String password = scanner.nextLine();
        	
        	
        	
        	User newUser;
        	switch (roleChoice) {
        	case "1": newUser = new Admin(String.valueOf(adminIdCounter++), name, email, password); break;
        	case "2": newUser = new Technician(String.valueOf(techIdCounter++),name, email, password); break;
        	case "3": newUser = new Customer(String.valueOf(custIdCounter++), name, email, password); break;
        	default: throw new InvalidInputException("Invalid role choice!");
        	}
        	users.put(email, newUser);
        	System.out.println("✅ Account created successfully!");
    }


    private static void login() throws InvalidInputException {
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();
        User user = users.get(email);
        if (user == null) throw new InvalidInputException("No such user found!");
        
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        System.out.println("\nWelcome, " + user.getName());
        user.viewDashboard();
        
        if(!password.equals(user.getPassword())) throw new InvalidInputException("Wrong password!");
        
        if (user instanceof Admin) adminMenu((Admin) user);
        else if (user instanceof Technician) technicianMenu((Technician) user);
        else if (user instanceof Customer) customerMenu((Customer) user);
    }

    // ------------------- ADMIN MENU -------------------
    private static void adminMenu(Admin admin) {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Create Repair Job");
            System.out.println("2. Assign Job to Technician");
            System.out.println("3. Update Job Cost");
            System.out.println("4. Complete Job");
            System.out.println("5. Manage Suppliers");
            System.out.println("6. View All Jobs");
            System.out.println("7. Logout");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter equipment ID: ");
                        String eqId = scanner.nextLine();
                        RepairJob job = repairService.createJob(eqId);
                        System.out.println("✅ Job created with ID: " + job.getJobId());
                        break;
                    case "2":
                        System.out.print("Enter Job ID: ");
                        String jobIdAssign = scanner.nextLine();
                        System.out.print("Enter Technician ID: ");
                        String techId = scanner.nextLine();
                        repairService.assignJob(jobIdAssign, techId);
                        System.out.println("✅ Job assigned successfully!");
                        break;
                    case "3":
                        System.out.print("Enter Job ID: ");
                        String jobIdCost = scanner.nextLine();
                        System.out.print("Enter cost: ");
                        double cost = Double.parseDouble(scanner.nextLine());
                        repairService.updateJobCost(jobIdCost, cost);
                        System.out.println("✅ Job cost updated!");
                        break;
                    case "4":
                        System.out.print("Enter Job ID: ");
                        String jobIdComplete = scanner.nextLine();
                        repairService.completeJob(jobIdComplete);
                        System.out.println("✅ Job marked as completed!");
                        break;
                    case "5": manageSuppliers(); break;
                    case "6":
                        for (RepairJob r : repairService.getAllJobs()) {
                            System.out.println(r.getJobId() + " | " + r.getStatus() + " | " + r.getCost());
                        }
                        break;
                    case "7": return;
                    default: throw new InvalidInputException("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ------------------- TECHNICIAN MENU -------------------
    private static void technicianMenu(Technician tech) {
        while (true) {
            System.out.println("\n--- Technician Menu ---");
            System.out.println("1. View Assigned Jobs");
            System.out.println("2. Update Job Status");
            System.out.println("3. Logout");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        for (RepairJob r : repairService.getAllJobs()) {
                            if (tech.getId().equals(r.getTechnicianId())) {
                                System.out.println(r.getJobId() + " | " + r.getStatus());
                            }
                        }
                        break;
                    case "2":
                        System.out.print("Enter Job ID: ");
                        String jobId = scanner.nextLine();
                        System.out.print("Enter new status: ");
                        String status = scanner.nextLine();
                        repairService.getJob(jobId).updateStatus(status);
                        System.out.println("✅ Job status updated!");
                        break;
                    case "3": return;
                    default: throw new InvalidInputException("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ------------------- CUSTOMER MENU -------------------
    private static void customerMenu(Customer customer) {
        while (true) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. Book Repair");
            System.out.println("2. View My Jobs");
            System.out.println("3. Receive Promo");
            System.out.println("4. Logout");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter equipment ID: ");
                        String eqId = scanner.nextLine();
                        RepairJob job = repairService.createJob(eqId);
                        notificationService.sendRepairReadyNotification(customer, job.getJobId());
                        System.out.println("✅ Repair job booked!");
                        break;
                    case "2":
                        for (RepairJob r : repairService.getAllJobs()) {
                            if (customer.getId().equals(r.getEquipmentId())) { // Just an example match
                                System.out.println(r.getJobId() + " | " + r.getStatus());
                            }
                        }
                        break;
                    case "3":
                        notificationService.sendPromotionalOffer(customer, "20% discount on next repair!");
                        break;
                    case "4": return;
                    default: throw new InvalidInputException("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // ------------------- SUPPLIER MANAGEMENT -------------------
    private static void manageSuppliers() {
        while (true) {
            System.out.println("\n--- Supplier Management ---");
            System.out.println("1. Add Supplier");
            System.out.println("2. Remove Supplier");
            System.out.println("3. List Suppliers");
            System.out.println("4. Back");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter Supplier ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Supplier Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Location: ");
                    String loc = scanner.nextLine();
                    supplierService.addSupplier(new SparePartSupplier(id, name, loc));
                    break;
                case "2":
                    System.out.print("Enter Supplier ID to remove: ");
                    supplierService.removeSupplier(scanner.nextLine());
                    break;
                case "3":
                    for (SparePartSupplier s : supplierService.listSuppliers()) {
                        System.out.println(s.getSupplierId() + " | " + s.getName() + " | " + s.getLocation());
                    }
                    break;
                case "4": return;
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
