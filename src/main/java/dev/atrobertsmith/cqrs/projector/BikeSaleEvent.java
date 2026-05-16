package dev.atrobertsmith.cqrs.projector;

import java.util.UUID;

public record BikeSaleEvent(UUID customerId, String name, double salePrice) {
}
