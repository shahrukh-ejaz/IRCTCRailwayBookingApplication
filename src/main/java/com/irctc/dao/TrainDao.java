
package com.irctc.dao;

import java.util.List;

import jakarta.persistence.LockModeType;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import com.irctc.entity.Train;

@Repository
public class TrainDao {

    private final SessionFactory sessionFactory;

    public TrainDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Train> searchTrains(
            String source, String destination) {

        return sessionFactory.getCurrentSession()
                .createQuery(
                    "FROM Train t WHERE LOWER(t.source) = LOWER(:source) "
                    + "AND LOWER(t.destination) = LOWER(:destination)",
                    Train.class)
                .setParameter("source", source)
                .setParameter("destination", destination)
                .getResultList();
    }

    public Train findById(Long id) {

        return sessionFactory.getCurrentSession()
                .get(Train.class, id);
    }

    public Train findByIdForUpdate(Long id) {

        return sessionFactory.getCurrentSession()
                .find(
                    Train.class,
                    id,
                    LockModeType.PESSIMISTIC_WRITE
                );
    }
}
