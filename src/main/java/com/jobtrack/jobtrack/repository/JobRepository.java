package com.jobtrack.jobtrack.repository;

import com.jobtrack.jobtrack.model.Job;
import com.jobtrack.jobtrack.model.JobStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {

    Page<Job> findByStatus(JobStatus status, Pageable pageable);

    Page<Job> findAll(Pageable pageable);
}