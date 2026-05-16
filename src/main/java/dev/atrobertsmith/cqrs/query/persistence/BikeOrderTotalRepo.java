package dev.atrobertsmith.cqrs.query.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BikeOrderTotalRepo extends JpaRepository<BikeOrderTotalEntity, String> { }
