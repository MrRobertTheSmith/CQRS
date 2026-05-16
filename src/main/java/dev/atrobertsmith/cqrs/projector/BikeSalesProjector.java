package dev.atrobertsmith.cqrs.projector;

import dev.atrobertsmith.cqrs.query.persistence.BikeOrderTotalEntity;
import dev.atrobertsmith.cqrs.query.persistence.BikeOrderTotalRepo;
import dev.atrobertsmith.cqrs.query.persistence.CustomerOrderTotalEntity;
import dev.atrobertsmith.cqrs.query.persistence.CustomerOrderTotalRepo;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * The purpose of this class is to 'project' the raw events from the command package into what can be
 * thought of as aggregates for the read package
 */
@Service
public class BikeSalesProjector {
    private static final Logger LOG = LoggerFactory.getLogger(BikeSalesProjector.class);

    private final BikeOrderTotalRepo bikeOrderTotalRepo;
    private final CustomerOrderTotalRepo customerOrderTotalRepo;

    public BikeSalesProjector(BikeOrderTotalRepo bikeOrderTotalRepo, CustomerOrderTotalRepo customerOrderTotalRepo) {
        this.bikeOrderTotalRepo = bikeOrderTotalRepo;
        this.customerOrderTotalRepo = customerOrderTotalRepo;
    }

    @EventListener
    @Transactional
    public void on(BikeSaleEvent event) {
        updateCustomerTotal(event);
        updateBikeTotal(event);
    }

    private void updateBikeTotal(BikeSaleEvent event) {
        Optional<BikeOrderTotalEntity> existingBike = bikeOrderTotalRepo.findById(event.name().toLowerCase());

        BikeOrderTotalEntity bike;

        if (existingBike.isPresent()) {
            bike = existingBike.get();
            bike.setTotalSales(bike.getTotalSales() + event.salePrice());

            LOG.info("Updating: {}", bike);
        } else {
            bike = new BikeOrderTotalEntity();
            bike.setName(event.name().toLowerCase());
            bike.setTotalSales(event.salePrice());

            LOG.info("Creating: {}", bike);
        }

        bikeOrderTotalRepo.save(bike);
    }

    private void updateCustomerTotal(BikeSaleEvent event) {
        Optional<CustomerOrderTotalEntity> existingCustomer =
                customerOrderTotalRepo.findById(event.customerId());

        CustomerOrderTotalEntity customer;

        if (existingCustomer.isPresent()) {
            customer = existingCustomer.get();
            customer.setTotalSales(customer.getTotalSales() + event.salePrice());

            LOG.info("Updating: {}", customer);
        } else {
            customer = new CustomerOrderTotalEntity();
            customer.setId(event.customerId());
            customer.setTotalSales(event.salePrice());

            LOG.info("Creating: {}", customer);
        }

        customerOrderTotalRepo.save(customer);
    }
}
