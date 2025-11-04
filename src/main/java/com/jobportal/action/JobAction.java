package com.jobportal.action;

import com.jobportal.dao.JobDao;
import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import org.apache.struts2.interceptor.SessionAware;

import java.util.List;
import java.util.Map;

public class JobAction extends ActionSupport implements ModelDriven<Job>, SessionAware {

    private Job job = new Job();
    private Map<String, Object> session;
    private JobDao jobDao = new JobDao();
    private List<Job> jobList;

    public String postJob() {
        try {
            User employer = (User) session.get("user");
            if (employer == null || !"employer".equalsIgnoreCase(employer.getRole())) {
                addActionError("You must be an employer to post jobs.");
                return LOGIN;
            }

            job.setEmployer(employer);
            jobDao.saveJob(job);
            addActionMessage("Job posted successfully!");
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            addActionError("Failed to post job!");
            return ERROR;
        }
    }

    public String listJobs() {
        jobList = jobDao.getAllJobs();
        return SUCCESS;
    }

    public String employerJobs() {
        User employer = (User) session.get("user");
        if (employer != null) {
            jobList = jobDao.getJobsByEmployer(employer);
        }
        return SUCCESS;
    }

    public List<Job> getJobList() {
        return jobList;
    }

    @Override
    public Job getModel() {
        return job;
    }

    @Override
    public void setSession(Map<String, Object> map) {
        this.session = map;
    }
}

