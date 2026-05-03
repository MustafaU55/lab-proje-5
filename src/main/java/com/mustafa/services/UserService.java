package com.mustafa.services;

import java.util.List;

import com.mustafa.entities.User;

public interface UserService {
    public List<User> list();
    public boolean delete(User user);
    public boolean saveUser(User user);
    public boolean updateUser(User user);
    public User getUser(int id);
    public void removeUser(int id);
}