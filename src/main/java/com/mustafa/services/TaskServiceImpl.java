package com.mustafa.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mustafa.dao.TaskDao;
import com.mustafa.entities.Task;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskDao taskDao;

    @Override
    public List<Task> list() {
        return taskDao.list();
    }

    @Override
    public boolean saveTask(Task task) {
        return taskDao.saveTask(task);
    }

    @Override
    public boolean deleteTask(Task task) {
        return taskDao.deleteTask(task);
    }

    @Override
    public Task getTask(int id) {
        return taskDao.getTask(id);
    }
}