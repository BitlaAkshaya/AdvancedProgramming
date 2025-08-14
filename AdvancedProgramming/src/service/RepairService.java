package service;

import model.*;
import exceptions.*;
import java.util.*;

public class RepairService {
    private Map<String, RepairJob> jobs = new HashMap<>();
    private int jobCounter = 1;

    public RepairJob createJob(String equipmentId) {
        String jobId = "JOB" + (jobCounter++);
        RepairJob job = new RepairJob(jobId, equipmentId);
        jobs.put(jobId, job);
        return job;
    }

    public void assignJob(String jobId, String technicianId) throws JobNotFoundException {
        RepairJob job = getJob(jobId);
        job.assignTechnician(technicianId);
    }

    public void assessJob(String jobId, double cost) throws JobNotFoundException {
        RepairJob job = getJob(jobId);
        job.assessJob(cost); // sets cost + status = "Job Assessed"
    }

    public void completeJob(String jobId) throws JobNotFoundException {
        RepairJob job = getJob(jobId);
        job.completeJob();
    }

    // Updated: now just delegates to assessJob()
    public void updateJobCost(String jobId, double cost)
            throws JobNotFoundException, InvalidInputException {
        if (cost < 0) {
            throw new InvalidInputException("Cost cannot be negative.");
        }
        assessJob(jobId, cost);
    }

    public RepairJob getJob(String jobId) throws JobNotFoundException {
        RepairJob job = jobs.get(jobId);
        if (job == null) throw new JobNotFoundException("Job ID " + jobId + " not found.");
        return job;
    }

    public List<RepairJob> getAllJobs() {
        return new ArrayList<>(jobs.values());
    }
}
