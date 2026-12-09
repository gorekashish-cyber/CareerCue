package com.jobtrack.jobtrack.controller;

import com.jobtrack.jobtrack.model.Job;
import com.jobtrack.jobtrack.service.JobService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.jobtrack.jobtrack.model.JobStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * REST controller for managing job applications.
 * Supports CRUD operations, filtering, pagination, and sorting.
 */
@RestController
@CrossOrigin(origins = {"http://localhost:5173", "https://jobtrack-frontend-ten.vercel.app"})
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    public Job createJob(@Valid @RequestBody Job job) {
        return jobService.saveJob(job);
    }

    @GetMapping
    public Page<Job> getAllJobs(
            @RequestParam(required = false) JobStatus status,
            Pageable pageable) {

        if (status != null) {
            return jobService.getJobsByStatus(status, pageable);
        }

        return jobService.getAllJobs(pageable);
    }

    @GetMapping("/{id}")
    public Job getJobById(@PathVariable Long id) {
        return jobService.getJobById(id);
    }

    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id, @Valid @RequestBody Job job) {
        return jobService.updateJob(id, job);
    }
    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
    }
}