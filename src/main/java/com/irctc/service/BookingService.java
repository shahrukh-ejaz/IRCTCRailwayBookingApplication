package com.irctc.service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.irctc.dao.BookingDao;
import com.irctc.dao.PassengerDao;
import com.irctc.dao.TrainDao;
import com.irctc.entity.Booking;
import com.irctc.entity.Passenger;
import com.irctc.entity.Train;

@Service
public class BookingService {

    private final BookingDao bookingDao;
    private final PassengerDao passengerDao;
    private final TrainDao trainDao;

    public BookingService(
            BookingDao bookingDao,
            PassengerDao passengerDao,
            TrainDao trainDao) {

        this.bookingDao = bookingDao;
        this.passengerDao = passengerDao;
        this.trainDao = trainDao;
    }

    @Transactional
    public Booking bookTicket(
            Long passengerId,
            Long trainId,
            LocalDate journeyDate) {

        if (journeyDate == null || journeyDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Journey date cannot be in the past.");
        }

        // Lock train row until transaction finishes.
        Train train = trainDao.findByIdForUpdate(trainId);

        if (train == null) {
            throw new IllegalArgumentException("Train not found.");
        }

        Passenger passenger = passengerDao.findById(passengerId);

        if (passenger == null) {
            throw new IllegalArgumentException("Passenger not found.");
        }

        // Get already confirmed seats for this train and date.
        Set<Integer> bookedSeats = new HashSet<>(
                bookingDao.getBookedSeats(trainId, journeyDate));

        int availableSeat = 0;

        for (int seat = 1; seat <= train.getTotalSeats(); seat++) {
            if (!bookedSeats.contains(seat)) {
                availableSeat = seat;
                break;
            }
        }

        if (availableSeat == 0) {
            throw new IllegalStateException(
                    "No seats available for this journey.");
        }

        Booking booking = new Booking();

        booking.setPnrNumber(
                "PNR" + UUID.randomUUID().toString()
                        .replace("-", "").substring(0, 10).toUpperCase());

        booking.setPassenger(passenger);
        booking.setTrain(train);
        booking.setJourneyDate(journeyDate);
        booking.setSeatNumber(availableSeat);
        booking.setBookingStatus("CONFIRMED");
        booking.setBookingDate(LocalDate.now());

        bookingDao.save(booking);

        return booking;
    }

    @Transactional(readOnly = true)
    public Booking trackBooking(String pnr) {

        Booking booking = bookingDao.findByPnr(pnr);

        if (booking == null) {
            throw new IllegalArgumentException("PNR number not found.");
        }

        return booking;
    }

    @Transactional
    public Booking cancelBooking(String pnr) {

        Booking booking = bookingDao.findByPnr(pnr);

        if (booking == null) {
            throw new IllegalArgumentException("PNR number not found.");
        }

        if (!"CONFIRMED".equals(booking.getBookingStatus())) {
            throw new IllegalStateException(
                    "This booking cannot be cancelled.");
        }

        booking.setBookingStatus("CANCELLED");

        return booking;
    }
}