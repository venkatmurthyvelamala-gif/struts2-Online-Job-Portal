package com.jobportal.dao;


import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import com.jobportal.model.Application;
import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.jobportal.util.HibernateUtil;

import java.util.List;

public class ApplicationDao {

    public void applyForJob(User jobSeeker, Job job) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // check if already applied
        Query<Application> q = session.createQuery("FROM Application WHERE jobSeeker=:js AND job=:j", Application.class);
        q.setParameter("js", jobSeeker);
        q.setParameter("j", job);

        Application existing = q.uniqueResult();
        if (existing == null) {
            Application app = new Application();
            app.setJob(job);
            app.setJobSeeker(jobSeeker);
            app.setStatus("Pending");
            session.save(app);
        }

        tx.commit();
        session.close();
    }

    public List<Application> getApplicationsByJob(Job job) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Application> q = session.createQuery("FROM Application WHERE job=:j", Application.class);
        q.setParameter("j", job);
        List<Application> apps = q.list();
        session.close();
        return apps;
    }

    public List<Application> getApplicationsByUser(User user) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Application> q = session.createQuery("FROM Application WHERE jobSeeker=:u", Application.class);
        q.setParameter("u", user);
        List<Application> apps = q.list();
        session.close();
        return apps;
    }
}

