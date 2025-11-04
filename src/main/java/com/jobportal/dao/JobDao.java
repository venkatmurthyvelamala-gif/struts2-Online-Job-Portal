package com.jobportal.dao;


import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.jobportal.util.HibernateUtil;

import java.util.List;

public class JobDao {

    public void saveJob(Job job) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(job);
        tx.commit();
        session.close();
    }

    public List<Job> getAllJobs() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Job> jobs = session.createQuery("FROM Job", Job.class).list();
        session.close();
        return jobs;
    }

    public List<Job> getJobsByEmployer(User employer) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Job> query = session.createQuery("FROM Job WHERE employer=:emp", Job.class);
        query.setParameter("emp", employer);
        List<Job> jobs = query.list();
        session.close();
        return jobs;
    }

    public Job getJobById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Job job = session.get(Job.class, id);
        session.close();
        return job;
    }
}

