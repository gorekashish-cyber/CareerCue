package com.jobtrack.jobtrack.service;

import com.jobtrack.jobtrack.model.Job;
import com.jobtrack.jobtrack.repository.JobRepository;
import org.springframework.stereotype.Service;
import com.jobtrack.jobtrack.model.JobStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;
import com.jobtrack.jobtrack.exception.JobNotFoundException;

/**
 * Handles business logic for job applications
 * and communicates with the job repository.
 */
@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    /**
     * Saves a job application and sets the application date
     * to the current date when it is not provided.
     */
    public Job saveJob(Job job) {
        if (job.getApplicationDate() == null) {
            job.setApplicationDate(LocalDate.now());
        }

        return jobRepository.save(job);
    }


    public Page<Job> getAllJobs(Pageable pageable) {
        return jobRepository.findAll(pageable);
    }

    /**
     * Retrieves a job application by its ID.
     * Throws an exception if the job does not exist.
     */
    public Job getJobById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException("Job not found"));
    }

    /**
     * Updates an existing job application.
     * Throws an exception if the job does not exist.
     */
    public Job updateJob(Long id, Job updatedJob) {
        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException("Job not found"));

        existingJob.setCompanyName(updatedJob.getCompanyName());
        existingJob.setRole(updatedJob.getRole());
        existingJob.setLocation(updatedJob.getLocation());
        existingJob.setStatus(updatedJob.getStatus());
        existingJob.setJobUrl(updatedJob.getJobUrl());
        if (updatedJob.getApplicationDate() != null) {
            existingJob.setApplicationDate(updatedJob.getApplicationDate());
        }
        existingJob.setNotes(updatedJob.getNotes());

        return jobRepository.save(existingJob);
    }

    /**
     * Deletes a job application by its ID.
     * Throws an exception if the job does not exist.
     */
    public void deleteJob(Long id) {
        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() -> new JobNotFoundException("Job not found"));

        jobRepository.delete(existingJob);
    }

    /**
     * Retrieves job applications filtered by status
     * with pagination and sorting support.
     */
    public Page<Job> getJobsByStatus(JobStatus status, Pageable pageable) {
        return jobRepository.findByStatus(status, pageable);
    }
}