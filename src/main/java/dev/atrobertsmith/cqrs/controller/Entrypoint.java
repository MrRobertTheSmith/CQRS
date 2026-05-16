package dev.atrobertsmith.cqrs.controller;

import dev.atrobertsmith.cqrs.command.commands.CreateSaleCommand;
import dev.atrobertsmith.cqrs.command.service.BikeSaleAggregator;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class Entrypoint {
    private final BikeSaleAggregator aggregator;

    public Entrypoint(BikeSaleAggregator aggregator) {
        this.aggregator = aggregator;
    }

    @GetMapping("/")
    public String get() {
        return "index";
    }

    @PostMapping("/sales")
    public String createSale(CreateSaleCommand command) {
        aggregator.handleBikeSaleCommand(command);
        return "redirect:/";
    }
}
