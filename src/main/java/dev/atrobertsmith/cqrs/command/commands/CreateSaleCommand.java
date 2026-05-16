package dev.atrobertsmith.cqrs.command.commands;

import java.util.UUID;

public record CreateSaleCommand(UUID customerId, String bikeName, double cost) {
}
