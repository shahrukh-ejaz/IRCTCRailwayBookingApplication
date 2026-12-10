package com.irctc.dao;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.irctc.entity.Passenger;

@Repository
public class PassengerDao {

    private final SessionFactory sessionFactory;

    public PassengerDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void save(Passenger passenger) {
        sessionFactory.getCurrentSession().persist(passenger);
    }

    public Passenger findById(Long id) {
        return sessionFactory.getCurrentSession()
                .get(Passenger.class, id);
    }

    public Passenger findByMobile(String mobile) {

        return sessionFactory.getCurrentSession()
                .createQuery(
                    "FROM Passenger p WHERE p.mobileNumber = :mobile",
                    Passenger.class)
                .setParameter("mobile", mobile)
                .uniqueResult();
    }
}