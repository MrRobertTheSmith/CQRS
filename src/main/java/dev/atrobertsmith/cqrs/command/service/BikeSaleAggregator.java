package dev.atrobertsmith.cqrs.command.service;

import dev.atrobertsmith.cqrs.command.commands.CreateSaleCommand;
import dev.atrobertsmith.cqrs.command.persistence.BikeSaleEntity;
import dev.atrobertsmith.cqrs.command.persistence.BikeSaleWriteRepo;
import dev.atrobertsmith.cqrs.projector.BikeSaleEvent;
import jakarta.transaction.Transactional;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class BikeSaleAggregator {
    private final BikeSaleWriteRepo writeRepo;
    private final ApplicationEventPublisher eventPublisher;

    public BikeSaleAggregator(BikeSaleWriteRepo writeRepo, ApplicationEventPublisher eventPublisher) {
        this.writeRepo = writeRepo;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public void handleBikeSaleCommand(CreateSaleCommand command) {
        BikeSaleEntity entity = new BikeSaleEntity();
        entity.setCustomerId(command.customerId());
        entity.setName(command.bikeName().toLowerCase());
        entity.setSalePrice(command.cost());

        writeRepo.save(entity);

        BikeSaleEvent event = new BikeSaleEvent(command.customerId(), command.bikeName().toLowerCase(), command.cost());

        eventPublisher.publishEvent(event);
    }
}
