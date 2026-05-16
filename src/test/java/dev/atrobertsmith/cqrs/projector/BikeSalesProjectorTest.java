package dev.atrobertsmith.cqrs.projector;

import dev.atrobertsmith.cqrs.query.persistence.BikeOrderTotalEntity;
import dev.atrobertsmith.cqrs.query.persistence.BikeOrderTotalRepo;
import dev.atrobertsmith.cqrs.query.persistence.CustomerOrderTotalEntity;
import dev.atrobertsmith.cqrs.query.persistence.CustomerOrderTotalRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class BikeSalesProjectorTest {

    @Mock
    private BikeOrderTotalRepo mockBikeTotalRepo;

    @Mock
    private CustomerOrderTotalRepo mockCustomerTotalRepo;

    @Captor
    private ArgumentCaptor<BikeOrderTotalEntity> bikeOrderTotalEntityArgumentCaptor;

    @Captor
    private ArgumentCaptor<CustomerOrderTotalEntity> customerOrderTotalEntityArgumentCaptor;

    private BikeSalesProjector target;

    @BeforeEach
    void setUp() {
        target = new BikeSalesProjector(mockBikeTotalRepo, mockCustomerTotalRepo);
    }

    //It would be better to split the unit tests to cover customer and bike separately

    @Test
    void newCustomerAndBikeHandledCorrectly() {
        //GIVEN
        UUID customerId = UUID.randomUUID();
        BikeSaleEvent event = new BikeSaleEvent(customerId, "boardman", 999999);

        //WHEN
        target.on(event);

        //THEN
        verify(mockBikeTotalRepo, times(1)).findById("boardman");
        verify(mockCustomerTotalRepo, times(1)).findById(customerId);

        verify(mockBikeTotalRepo, times(1)).save(bikeOrderTotalEntityArgumentCaptor.capture());
        verify(mockCustomerTotalRepo, times(1)).save(customerOrderTotalEntityArgumentCaptor.capture());

        assertThat(bikeOrderTotalEntityArgumentCaptor.getValue().getTotalSales(), is(999999.0));
        assertThat(bikeOrderTotalEntityArgumentCaptor.getValue().getName(), is("boardman"));

        assertThat(customerOrderTotalEntityArgumentCaptor.getValue().getTotalSales(), is(999999.0));
        assertThat(customerOrderTotalEntityArgumentCaptor.getValue().getId(), is(customerId));
    }

    @Test
    void updateCustomerAndBikeHandledCorrectly() {
        //GIVEN
        UUID customerId = UUID.randomUUID();
        BikeSaleEvent event = new BikeSaleEvent(customerId, "boardman", 999999);

        //AND
        BikeOrderTotalEntity existingBikeTotalEntity = new BikeOrderTotalEntity();
        existingBikeTotalEntity.setName("boardman");
        existingBikeTotalEntity.setTotalSales(10_000_000);
        given(mockBikeTotalRepo.findById("boardman")).willReturn(Optional.of(existingBikeTotalEntity));

        CustomerOrderTotalEntity existingCustomerTotalEntity = new CustomerOrderTotalEntity();
        existingCustomerTotalEntity.setId(customerId);
        existingCustomerTotalEntity.setTotalSales(6_000_000);
        given(mockCustomerTotalRepo.findById(customerId)).willReturn(Optional.of(existingCustomerTotalEntity));

        //WHEN
        target.on(event);

        //THEN
        verify(mockBikeTotalRepo, times(1)).save(bikeOrderTotalEntityArgumentCaptor.capture());
        verify(mockCustomerTotalRepo, times(1)).save(customerOrderTotalEntityArgumentCaptor.capture());

        assertThat(bikeOrderTotalEntityArgumentCaptor.getValue().getTotalSales(), is(10999999.0));
        assertThat(bikeOrderTotalEntityArgumentCaptor.getValue().getName(), is("boardman"));

        assertThat(customerOrderTotalEntityArgumentCaptor.getValue().getTotalSales(), is(6999999.0));
        assertThat(customerOrderTotalEntityArgumentCaptor.getValue().getId(), is(customerId));
    }

    @ParameterizedTest
    @ValueSource(strings = {"boardman", "Boardman", "BoaRdMAn"})
    void inconsistentCasingHandledCorrectly(String bikeName) {
        //GIVEN
        UUID customerId = UUID.randomUUID();
        BikeSaleEvent event = new BikeSaleEvent(customerId, bikeName, 999999);

        //WHEN
        target.on(event);

        //THEN
        verify(mockBikeTotalRepo, times(1)).findById("boardman");
    }
}