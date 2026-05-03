package com.mustafa.dao;

import java.util.List;

import com.mustafa.entities.User;

public interface UserDao {
    public List<User> list();           
    public boolean delete(User user);   
    public User getUser(int id);        
    public void removeUser(int id);     
    public boolean saveUser(User user); 
    public boolean updateUser(User user);
}