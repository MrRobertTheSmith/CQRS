package dev.atrobertsmith.cqrs.query.service;

import dev.atrobertsmith.cqrs.query.persistence.BikeOrderTotalEntity;
import dev.atrobertsmith.cqrs.query.persistence.BikeOrderTotalRepo;
import dev.atrobertsmith.cqrs.query.persistence.CustomerOrderTotalEntity;
import dev.atrobertsmith.cqrs.query.persistence.CustomerOrderTotalRepo;
import dev.atrobertsmith.cqrs.query.queries.BikeTotal;
import dev.atrobertsmith.cqrs.query.queries.CustomerTotal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class BikeSaleReaderTest {
    @Mock
    private BikeOrderTotalRepo mockBikeTotalRepo;

    @Mock
    private CustomerOrderTotalRepo mockCustomerTotalRepo;

    private BikeSaleReader target;

    @BeforeEach
    void setUp() {
        target = new BikeSaleReader(mockBikeTotalRepo, mockCustomerTotalRepo);
    }

    @Test
    void allBikesTotalsHappyPath() {
        //GIVEN
        BikeOrderTotalEntity bikeEntity = new BikeOrderTotalEntity();
        bikeEntity.setTotalSales(1234123.1);
        bikeEntity.setName("boardman");

        BikeOrderTotalEntity bikeEntity2 = new BikeOrderTotalEntity();
        bikeEntity2.setTotalSales(2434);
        bikeEntity2.setName("canyon");

        List<BikeOrderTotalEntity> bikes = new ArrayList<>();
        bikes.add(bikeEntity);
        bikes.add(bikeEntity2);
        given(mockBikeTotalRepo.findAll()).willReturn(bikes);

        //WHEN
        Set<BikeTotal> bikeTotals = target.allBikesTotals();

        //THEN
        assertThat(bikeTotals.size(), is(2));
        System.out.println(bikeTotals);
    }

    @Test
    void allCustomersTotalsHappyPath() {
        //GIVEN
        UUID id = UUID.randomUUID();
        CustomerOrderTotalEntity customerEntity = new CustomerOrderTotalEntity();
        customerEntity.setTotalSales(1234123.1);
        customerEntity.setId(id);

        CustomerOrderTotalEntity customerEntity2 = new CustomerOrderTotalEntity();
        customerEntity2.setTotalSales(2434);
        customerEntity2.setId(id);

        List<CustomerOrderTotalEntity> customers = new ArrayList<>();
        customers.add(customerEntity);
        customers.add(customerEntity2);
        given(mockCustomerTotalRepo.findAll()).willReturn(customers);

        //WHEN
        Set<CustomerTotal> customerTotals = target.allCustomersTotals();

        //THEN
        assertThat(customerTotals.size(), is(2));
        System.out.println(customerTotals);
    }

    @Test
    void getAllIDs() {
        //GIVEN
        UUID id = UUID.randomUUID();
        CustomerOrderTotalEntity customerEntity = new CustomerOrderTotalEntity();
        customerEntity.setTotalSales(1234123.1);
        customerEntity.setId(id);

        CustomerOrderTotalEntity customerEntity2 = new CustomerOrderTotalEntity();
        customerEntity2.setTotalSales(2434);
        customerEntity2.setId(id);

        List<CustomerOrderTotalEntity> customers = new ArrayList<>();
        customers.add(customerEntity);
        customers.add(customerEntity2);
        given(mockCustomerTotalRepo.findAll()).willReturn(customers);

        //WHEN
        Set<UUID> result = target.allCustomerIDs();

        //THEN
        assertThat(result.size(), is(1));
        System.out.println(result);
    }
}