package dev.atrobertsmith.cqrs.query.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

// key is bike name and the rows are updated with computed totals
@Entity
public class BikeOrderTotalEntity {

    @Id
    private String name; //Bike name. Okay in reality this should still be an id really

    private double totalSales;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(double totalSales) {
        this.totalSales = totalSales;
    }
}
