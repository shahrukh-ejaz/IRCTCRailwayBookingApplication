package com.irctc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.irctc.dao.PassengerDao;
import com.irctc.entity.Passenger;

@Service
public class PassengerService {

    private final PassengerDao passengerDao;

    public PassengerService(PassengerDao passengerDao) {
        this.passengerDao = passengerDao;
    }

    @Transactional
    public Passenger registerPassenger(Passenger passenger) {

        if (passengerDao.findByMobile(
                passenger.getMobileNumber()) != null) {
            throw new IllegalArgumentException(
                    "Mobile number already registered.");
        }

        passengerDao.save(passenger);
        return passenger;
    }

    @Transactional(readOnly = true)
    public Passenger getPassenger(Long id) {
        return passengerDao.findById(id);
    }
}