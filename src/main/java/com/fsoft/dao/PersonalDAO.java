package com.fsoft.dao;

import com.fsoft.entity.Personal;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class PersonalDAO {

    public void save(Personal p) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public List<Personal> searchByFirstName(String firstName) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Personal WHERE firstName LIKE :name", Personal.class)
                    .setParameter("name", "%" + firstName + "%")
                    .list();
        }
    }

    public Personal getById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Personal.class, id);
        }
    }

    public void update(Personal p) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

    public void delete(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Personal p = session.get(Personal.class, id);
            if (p != null) session.delete(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }
}