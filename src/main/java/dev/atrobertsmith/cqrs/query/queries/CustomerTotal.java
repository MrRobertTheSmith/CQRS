package dev.atrobertsmith.cqrs.query.queries;

import java.util.UUID;

public record CustomerTotal(UUID customerId, double salesTotal) { }
