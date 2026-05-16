package dev.atrobertsmith.cqrs.query.service;

import dev.atrobertsmith.cqrs.query.persistence.BikeOrderTotalRepo;
import dev.atrobertsmith.cqrs.query.persistence.CustomerOrderTotalRepo;
import dev.atrobertsmith.cqrs.query.queries.BikeTotal;
import dev.atrobertsmith.cqrs.query.queries.CustomerTotal;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ReadProjections {

    private final BikeOrderTotalRepo bikeOrderTotalRepo;
    private final CustomerOrderTotalRepo customerOrderTotalRepo;

    public ReadProjections(BikeOrderTotalRepo bikeOrderTotalRepo, CustomerOrderTotalRepo customerOrderTotalRepo) {
        this.bikeOrderTotalRepo = bikeOrderTotalRepo;
        this.customerOrderTotalRepo = customerOrderTotalRepo;
    }

    public Set<BikeTotal> allBikes() {
        return bikeOrderTotalRepo.findAll()
                .stream()
                .map(e -> new BikeTotal(e.getName(), e.getTotalSales()))
                .collect(Collectors.toSet());
    }

    public Set<CustomerTotal> allCustomers() {
        return customerOrderTotalRepo.findAll()
                .stream()
                .map(e -> new CustomerTotal(e.getId(), e.getTotalSales()))
                .collect(Collectors.toSet());
    }
}
