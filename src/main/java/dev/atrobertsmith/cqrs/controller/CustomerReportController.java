package dev.atrobertsmith.cqrs.controller;

import dev.atrobertsmith.cqrs.query.queries.CustomerTotal;
import dev.atrobertsmith.cqrs.query.service.BikeSaleReader;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Set;

@Controller
public class CustomerReportController {

    public final BikeSaleReader reader;

    public CustomerReportController(BikeSaleReader reader) {
        this.reader = reader;
    }

    @GetMapping("/reports/customers")
    public String getBikeReport(Model model) {
        Set<CustomerTotal> report = reader.allCustomersTotals();

        model.addAttribute("report", report);

        return "reports/customers";
    }
}