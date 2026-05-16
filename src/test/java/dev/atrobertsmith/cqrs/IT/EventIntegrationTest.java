package dev.atrobertsmith.cqrs.IT;

import dev.atrobertsmith.cqrs.command.service.BikeSaleAggregator;
import dev.atrobertsmith.cqrs.command.commands.CreateSaleCommand;
import dev.atrobertsmith.cqrs.query.persistence.BikeOrderTotalEntity;
import dev.atrobertsmith.cqrs.query.persistence.BikeOrderTotalRepo;
import dev.atrobertsmith.cqrs.query.persistence.CustomerOrderTotalEntity;
import dev.atrobertsmith.cqrs.query.persistence.CustomerOrderTotalRepo;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;
import java.util.UUID;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

// The transactional annotation will roll back the changes at the end of test
// This test class is VITAL to prove that the end to end projection works
@SpringBootTest
@Transactional
public class EventIntegrationTest {

    @Autowired
    private BikeSaleAggregator aggregator;

    @Autowired
    private CustomerOrderTotalRepo customerOrderTotalRepo;

    @Autowired
    private BikeOrderTotalRepo bikeOrderTotalRepo;

    @Test
    void eventFlowIT() {
        //GIVEN
        UUID customerId = UUID.randomUUID();
        CreateSaleCommand command = new CreateSaleCommand(customerId, "boardman", 999);

        //WHEN
        aggregator.handleBikeSaleCommand(command);

        //THEN
        Optional<BikeOrderTotalEntity> maybeBike = bikeOrderTotalRepo.findById("boardman");
        Optional<CustomerOrderTotalEntity> maybeCustomer = customerOrderTotalRepo.findById(customerId);

        assertThat(maybeBike.isPresent(), is(true));
        assertThat(maybeCustomer.isPresent(), is(true));
    }
}
