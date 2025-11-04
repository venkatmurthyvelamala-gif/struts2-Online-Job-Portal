package com.jobportal.action;

import com.jobportal.dao.ApplicationDao;
import com.jobportal.dao.JobDao;
import com.jobportal.model.Application;
import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.opensymphony.xwork2.ActionSupport;
import org.apache.struts2.interceptor.SessionAware;

import java.util.List;
import java.util.Map;

public class ApplicationAction extends ActionSupport implements SessionAware {

    private int jobId;
    private Map<String, Object> session;
    private ApplicationDao applicationDao = new ApplicationDao();
    private JobDao jobDao = new JobDao();
    private List<Application> applications;

    public String apply() {
        User jobSeeker = (User) session.get("user");
        if (jobSeeker == null || !"jobseeker".equalsIgnoreCase(jobSeeker.getRole())) {
            addActionError("Only job seekers can apply for jobs!");
            return LOGIN;
        }

        Job job = jobDao.getJobById(jobId);
        applicationDao.applyForJob(jobSeeker, job);
        addActionMessage("Applied successfully!");
        return SUCCESS;
    }

    public String myApplications() {
        User user = (User) session.get("user");
        if (user != null) {
            applications = applicationDao.getApplicationsByUser(user);
        }
        return SUCCESS;
    }

    public String jobApplications() {
        Job job = jobDao.getJobById(jobId);
        applications = applicationDao.getApplicationsByJob(job);
        return SUCCESS;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    @Override
    public void setSession(Map<String, Object> map) {
        this.session = map;
    }
}

