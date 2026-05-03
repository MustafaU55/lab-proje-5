package com.mustafa.daoImpl;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.mustafa.dao.UserDao;
import com.mustafa.entities.User;

@Repository
@Transactional
public class UserDaoImpl implements UserDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @SuppressWarnings("unchecked")
    public List<User> list() {
        return sessionFactory.getCurrentSession().createCriteria(User.class).list();
    }

    @Override
    public boolean delete(User user) {
        try {
            sessionFactory.getCurrentSession().delete(user);
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    @Override
    public boolean saveUser(User user) {
        sessionFactory.getCurrentSession().save(user);
        return true;
    }

    @Override
    public User getUser(int id) {
        return (User) sessionFactory.getCurrentSession().get(User.class, id);
    }

    @Override
    public void removeUser(int id) {
        User u = (User) sessionFactory.getCurrentSession().load(User.class, id);
        if (null != u) {
            sessionFactory.getCurrentSession().delete(u);
        }
    }

    @Override
    public boolean updateUser(User user) {
        sessionFactory.getCurrentSession().update(user);
        return true;
    }
}