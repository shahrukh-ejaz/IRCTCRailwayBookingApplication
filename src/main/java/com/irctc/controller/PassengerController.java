package com.irctc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.irctc.entity.Passenger;
import com.irctc.service.PassengerService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/passenger")
public class PassengerController {

    private final PassengerService passengerService;

    public PassengerController(PassengerService passengerService) {
        this.passengerService = passengerService;
    }

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("passenger", new Passenger());
        return "passenger-register";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("passenger") Passenger passenger,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "passenger-register";
        }

        try {
            Passenger saved =
                    passengerService.registerPassenger(passenger);

            model.addAttribute("passenger", saved);
            return "passenger-success";

        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            return "passenger-register";
        }
    }
}