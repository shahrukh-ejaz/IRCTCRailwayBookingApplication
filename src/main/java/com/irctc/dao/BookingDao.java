package com.irctc.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.hibernate.SessionFactory;

import com.irctc.entity.Booking;

@Repository
public class BookingDao {

    private final SessionFactory sessionFactory;

    public BookingDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void save(Booking booking) {
        sessionFactory.getCurrentSession().persist(booking);
    }

    public List<Integer> getBookedSeats(Long trainId, LocalDate date) {

        return sessionFactory.getCurrentSession()
                .createQuery(
                    "SELECT b.seatNumber FROM Booking b " +
                    "WHERE b.train.trainId = :trainId " +
                    "AND b.journeyDate = :date " +
                    "AND b.bookingStatus = 'CONFIRMED'",
                    Integer.class)
                .setParameter("trainId", trainId)
                .setParameter("date", date)
                .getResultList();
    }

    public Booking findByPnr(String pnr) {

        return sessionFactory.getCurrentSession()
                .createQuery(
                    "SELECT b FROM Booking b " +
                    "JOIN FETCH b.passenger " +
                    "JOIN FETCH b.train " +
                    "WHERE b.pnrNumber = :pnr",
                    Booking.class)
                .setParameter("pnr", pnr)
                .uniqueResult();
    }
}