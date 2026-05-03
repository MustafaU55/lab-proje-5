package com.mustafa.dao;

import java.util.List;

import com.mustafa.entities.Task;

public interface TaskDao {
    public List<Task> list();
    public boolean saveTask(Task task);
    public boolean deleteTask(Task task);
    public Task getTask(int id);
}