package model;

public class RepairJob {
    private String jobId;
    private String equipmentId;
    private String technicianId;
    private String status;
    private double cost;

    public RepairJob(String jobId, String equipmentId) {
        this.jobId = jobId;
        this.equipmentId = equipmentId;
        this.status = "New Job";
        this.cost = 0.0;
    }

    public String getJobId() { return jobId; }
    public String getEquipmentId() { return equipmentId; }
    public String getTechnicianId() { return technicianId; }
    public String getStatus() { return status; }
    public double getCost() { return cost; }

    public void assignTechnician(String techId) {
        this.technicianId = techId;
        this.status = "Assigned";
    }

    public void assessJob(double cost) {
        this.cost = cost;
        this.status = "Job Assessed";
    }

    public void completeJob() {
        this.status = "Completed";
    }
    public void updateStatus(String status) {
        this.status = status;
    }
}