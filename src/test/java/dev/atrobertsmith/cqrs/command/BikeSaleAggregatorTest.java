package dev.atrobertsmith.cqrs.command;

import dev.atrobertsmith.cqrs.command.commands.CreateSaleCommand;
import dev.atrobertsmith.cqrs.command.persistence.BikeSaleEntity;
import dev.atrobertsmith.cqrs.command.persistence.BikeSaleWriteRepo;
import dev.atrobertsmith.cqrs.command.service.BikeSaleAggregator;
import dev.atrobertsmith.cqrs.projector.BikeSaleEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

import java.util.UUID;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class BikeSaleAggregatorTest {

    @Mock
    private BikeSaleWriteRepo mockRepo;

    @Mock
    private ApplicationEventPublisher mockPublisher;

    @Captor
    private ArgumentCaptor<BikeSaleEntity> bikeSaleEntityArgumentCaptor;

    @Captor
    private ArgumentCaptor<BikeSaleEvent> bikeSaleEventArgumentCaptor;

    private BikeSaleAggregator target;

    @BeforeEach
    void setUp() {
        target = new BikeSaleAggregator(mockRepo, mockPublisher);
    }

    @Test
    void interactionBoundaryMinimalTest() {
        //GIVEN
        UUID uuid = UUID.randomUUID();
        CreateSaleCommand command = new CreateSaleCommand(uuid, "Boardman", 999999.0);

        //WHEN
        target.handleBikeSaleCommand(command);

        //THEN
        verify(mockRepo, times(1)).save(bikeSaleEntityArgumentCaptor.capture());
        assertThat(bikeSaleEntityArgumentCaptor.getValue().getCustomerId(), is(uuid));
        assertThat(bikeSaleEntityArgumentCaptor.getValue().getSalePrice(), is(999999.0));
        assertThat(bikeSaleEntityArgumentCaptor.getValue().getName(), is("Boardman"));

        verify(mockPublisher, times(1)).publishEvent(bikeSaleEventArgumentCaptor.capture());
        assertThat(bikeSaleEventArgumentCaptor.getValue().customerId(), is(uuid));
        assertThat(bikeSaleEventArgumentCaptor.getValue().salePrice(), is(999999.0));
        assertThat(bikeSaleEventArgumentCaptor.getValue().name(), is("Boardman"));
    }
}