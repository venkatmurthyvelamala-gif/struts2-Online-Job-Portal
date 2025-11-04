package com.jobportal.action;

import com.jobportal.dao.UserDao;
import com.jobportal.model.User;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import org.apache.struts2.interceptor.SessionAware;

import java.util.Map;

public class UserAction extends ActionSupport implements ModelDriven<User>, SessionAware {

    private User user = new User();
    private Map<String, Object> session;
    private UserDao userDao = new UserDao();
    
    public String loadRegister() {
    	return "LOAD_REGISTER";
    }

    public String register() {
        try {
        	if((user.getEmail()==null || user.getEmail().isEmpty())&&(user.getPassword()==null || user.getPassword().isEmpty())) {
        		return INPUT;
        	}
            userDao.save(user);
            addActionMessage("Registration successful! Please login.");
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            addActionError("Registration failed!");
            return ERROR;
        }
    }

    public String login() {
    	if((user.getEmail()==null || user.getEmail().isEmpty())&&(user.getPassword()==null || user.getPassword().isEmpty())) {
    		return INPUT;
    	}
        User u = userDao.login(user.getUsername(), user.getPassword());
        if (u != null) {
            session.put("user", u);
            if ("admin".equalsIgnoreCase(u.getRole())) {
                return "admin";
            } else if ("employer".equalsIgnoreCase(u.getRole())) {
                return "employer";
            } else {
                return "jobseeker";
            }
        } else {
            addActionError("Invalid username or password!");
            return INPUT;
        }
    }

    public String logout() {
        session.clear();
        addActionMessage("Logged out successfully!");
        return SUCCESS;
    }

    @Override
    public User getModel() {
        return user;
    }

    @Override
    public void setSession(Map<String, Object> map) {
        this.session = map;
    }
}