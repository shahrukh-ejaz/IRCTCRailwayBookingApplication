
package com.irctc.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.irctc.entity.Booking;
import com.irctc.service.BookingService;

@Controller
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/book")
    public String bookTicket(
            @RequestParam("trainId") Long trainId,
            @RequestParam("passengerId") Long passengerId,
            @RequestParam("journeyDate") LocalDate journeyDate,
            Model model) {

        Booking booking = bookingService.bookTicket(
                passengerId, trainId, journeyDate);

        model.addAttribute("booking", booking);

        return "booking-success";
    }

    @GetMapping("/track")
    public String showTrackingForm() {
        return "pnr-track";
    }

    @PostMapping("/track")
    public String trackBooking(
            @RequestParam("pnr") String pnr,
            Model model) {

        Booking booking = bookingService.trackBooking(pnr);

        model.addAttribute("booking", booking);

        return "booking-details";
    }

    @PostMapping("/cancel")
    public String cancelBooking(
            @RequestParam("pnr") String pnr,
            Model model) {

        Booking booking = bookingService.cancelBooking(pnr);

        model.addAttribute("booking", booking);

        return "booking-details";
    }
}
