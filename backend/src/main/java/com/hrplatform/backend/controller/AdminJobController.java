package com.hrplatform.backend.controller;

import com.hrplatform.backend.model.Job;
import com.hrplatform.backend.service.JobService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/jobs")
@CrossOrigin(origins = "http://localhost:5173")
@PreAuthorize("hasRole('ADMIN')")
public class AdminJobController {

    private final JobService jobService;

    public AdminJobController(JobService jobService) {
        this.jobService = jobService;
    }

    // ✅ CREATE JOB (Admin only)
    @PostMapping
    public Job createJob(@RequestBody Job job) {
        return jobService.createJob(job);
    }


    // ✅ Get all jobs (pagination + optional status filter)
    @GetMapping
    public Page<Job> getAllJobs(
            @RequestParam(defaultValue = "ALL") String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        if (status.equalsIgnoreCase("ALL")) {
            return jobService.getAllJobs(PageRequest.of(page, size));
        }
        return jobService.getJobsByStatus(status.toUpperCase(), PageRequest.of(page, size));
    }

    // ✅ Delete job
    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable String id) {
        jobService.deleteJob(id);
    }

    // ✅ Update job (Admin edit)
    @PutMapping("/{id}")
    public Job updateJob(@PathVariable String id, @RequestBody Job job) {
        return jobService.updateJob(id, job);
    }

    // ✅ Get job by id (for edit screen)
    @GetMapping("/{id}")
    public Job getById(@PathVariable String id) {
        return jobService.getJobById(id);
    }

    @PutMapping("/{id}/status")
    public Job updateJobStatus(@PathVariable String id, @RequestParam String status) {
        return jobService.updateJobStatus(id, status.toUpperCase());
    }

}
