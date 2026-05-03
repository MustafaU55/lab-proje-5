package com.mustafa.daoImpl;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.mustafa.dao.TaskDao;
import com.mustafa.entities.Task;

@Repository
@Transactional
public class TaskDaoImpl implements TaskDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @SuppressWarnings("unchecked")
    public List<Task> list() {
        return sessionFactory.getCurrentSession().createCriteria(Task.class).list();
    }

    @Override
    public boolean saveTask(Task task) {
        sessionFactory.getCurrentSession().saveOrUpdate(task);
        return true;
    }

    @Override
    public boolean deleteTask(Task task) {
        try {
            sessionFactory.getCurrentSession().delete(task);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public Task getTask(int id) {
        return (Task) sessionFactory.getCurrentSession().get(Task.class, id);
    }
}