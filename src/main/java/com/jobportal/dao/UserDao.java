package com.jobportal.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import com.jobportal.model.User;
import com.jobportal.util.HibernateUtil;

import java.util.List;

public class UserDao {

    public void save(User user) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(user);
        tx.commit();
        session.close();
    }

    public User login(String username, String password) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<User> query = session.createQuery("FROM User WHERE username=:u AND password=:p", User.class);
        query.setParameter("u", username);
        query.setParameter("p", password);
        User user = query.uniqueResult();
        session.close();
        return user;
    }

    public List<User> getAllUsers() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<User> list = session.createQuery("FROM User", User.class).list();
        session.close();
        return list;
    }

    public User getUserById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        User u = session.get(User.class, id);
        session.close();
        return u;
    }
}

