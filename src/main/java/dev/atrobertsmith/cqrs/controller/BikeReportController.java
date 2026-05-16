package dev.atrobertsmith.cqrs.controller;

import dev.atrobertsmith.cqrs.query.queries.BikeTotal;
import dev.atrobertsmith.cqrs.query.service.BikeSaleReader;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Set;

@Controller
public class BikeReportController {

    public final BikeSaleReader reader;

    public BikeReportController(BikeSaleReader reader) {
        this.reader = reader;
    }

    @GetMapping("/reports/bikes")
    public String getBikeReport(Model model) {
        Set<BikeTotal> report = reader.allBikesTotals();

        model.addAttribute("report", report);

        return "reports/bikes";
    }
}