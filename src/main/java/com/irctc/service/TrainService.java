
package com.irctc.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.irctc.dao.TrainDao;
import com.irctc.entity.Train;

@Service
public class TrainService {

    private final TrainDao trainDao;

    public TrainService(TrainDao trainDao) {
        this.trainDao = trainDao;
    }

    @Transactional(readOnly = true)
    public List<Train> searchTrains(
            String source, String destination) {

        if (source == null || source.isBlank()
                || destination == null || destination.isBlank()) {

            throw new IllegalArgumentException(
                    "Source and destination are required.");
        }

        return trainDao.searchTrains(
                source.trim(), destination.trim());
    }

    @Transactional(readOnly = true)
    public Train getTrainForBooking(Long trainId) {

        Train train = trainDao.findById(trainId);

        if (train == null) {
            throw new IllegalArgumentException("Train not found.");
        }

        return train;
    }
}
