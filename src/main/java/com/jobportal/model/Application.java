package com.jobportal.model;


import javax.persistence.*;

@Entity
@Table(name="applications")
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    private User jobSeeker;

    @ManyToOne
    private Job job;

    private String status; 
    // pending, approved, rejected

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public User getJobSeeker() {
		return jobSeeker;
	}

	public void setJobSeeker(User jobSeeker) {
		this.jobSeeker = jobSeeker;
	}

	public Job getJob() {
		return job;
	}

	public void setJob(Job job) {
		this.job = job;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
    
    
}

