package dev.atrobertsmith.cqrs.query.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

// Key is each customer and the rows are updated with computed totals
@Entity
@Table(name = "orders_per_customer")
public class CustomerOrderTotalEntity {

    // Customer ID so not generated
    @Id
    private UUID id;

    private double totalSales;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(double totalSales) {
        this.totalSales = totalSales;
    }

    @Override
    public String toString() {
        return "CustomerOrderTotalEntity{" +
                "id=" + id +
                ", totalSales=" + totalSales +
                '}';
    }
}
