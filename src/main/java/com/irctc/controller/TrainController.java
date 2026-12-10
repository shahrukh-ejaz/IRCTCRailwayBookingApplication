package com.irctc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.irctc.service.TrainService;

@Controller
@RequestMapping("/train")
public class TrainController {

    private final TrainService trainService;

    public TrainController(TrainService trainService) {
        this.trainService = trainService;
    }

    @GetMapping("/search")
    public String showSearchForm() {
        return "train-search";
    }

    @PostMapping("/search")
    public String searchTrains(
            @RequestParam("source") String source,
            @RequestParam("destination") String destination,
            Model model) {

        model.addAttribute(
                "trains",
                trainService.searchTrains(source, destination));

        model.addAttribute("source", source);
        model.addAttribute("destination", destination);

        return "train-results";
    }
}