package com.library.dao.impl;

import com.library.config.HbmConfig;
import com.library.dao.EventRegistrationDao;
import com.library.enums.AttendanceStatus;
import com.library.model.EventRegistration;
import com.library.model.Member;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class EventRegistrationDaoImpl implements EventRegistrationDao {

    private final SessionFactory sessionFactory;

    public EventRegistrationDaoImpl() {
        sessionFactory = HbmConfig.getSessionFactory();
    }

    @Override
    public EventRegistration save(EventRegistration registration) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(registration);
            transaction.commit();
            return registration;
        }
        catch(Exception e) {
            if(transaction != null)
                transaction.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public EventRegistration findById(int id) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            EventRegistration registration = session.find(EventRegistration.class,id);
            transaction.commit();
            return registration;
        }
        catch(Exception e) {
            if(transaction != null)
                transaction.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<EventRegistration> findAll() {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Query<EventRegistration> query = session.createQuery("from EventRegistration", EventRegistration.class);
            List<EventRegistration> list = query.list();
            transaction.commit();
            return list;
        }
        catch(Exception e) {
            if(transaction != null)
                transaction.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public EventRegistration update(EventRegistration registration) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.merge(registration);
            transaction.commit();
            return registration;
        }
        catch(Exception e) {
            if(transaction != null)
                transaction.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            EventRegistration registration = session.find(EventRegistration.class,id);
            if(registration != null) {
                session.remove(registration);
                transaction.commit();
                return;
            }
            transaction.rollback();
            throw new RuntimeException("Invalid ID given");
        }
        catch(Exception e) {
            if(transaction != null)
                transaction.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<EventRegistration> findRegistrationsForEvent(int eventId) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            String jpql = """
                    select er
                    from EventRegistration er
                    where er.event.id = ?1
                    """;

            Query<EventRegistration> query = session.createQuery(jpql, EventRegistration.class);
            query.setParameter(1, eventId);

            List<EventRegistration> list = query.list();
            transaction.commit();
            return list;
        }
        catch(Exception e) {
            if(transaction != null)
                transaction.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Member> findNoShowsForEvent(int eventId) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();

            String jpql = """
                    select er.member
                    from EventRegistration er
                    where er.event.id = ?1
                    and er.attendanceStatus = ?2
                    """;

            Query<Member> query = session.createQuery(jpql, Member.class);
            query.setParameter(1, eventId);
            query.setParameter(2, AttendanceStatus.NO_SHOW);

            List<Member> list = query.list();
            transaction.commit();
            return list;
        }
        catch(Exception e) {
            if(transaction != null)
                transaction.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }

}