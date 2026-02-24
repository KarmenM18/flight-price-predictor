
// Defines how Route data will be structured, and what attributes will be 

package com.faresignal.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "routes",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {
            "origin", "destination", "airline", "departure_date"
        })
    }
)

public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

     @Column(nullable = false, length = 3)
    private String origin;        // YYZ

    @Column(nullable = false, length = 3)
    private String destination;   // YVR

    @Column(nullable = false)
    private String airline;       // Air Canada

    @Column(nullable = false)
    private LocalDate departureDate;

    @Column(precision = 10, scale = 2)
    private BigDecimal currentPrice;

    private LocalDateTime lastPolled;

    @Version
    private int version;        

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getAirline() { return airline; }
    public void setAirline(String airline) { this.airline = airline; }

    public LocalDate getDepartureDate() { return departureDate; }
    public void setDepartureDate(LocalDate departureDate) { this.departureDate = departureDate; }

    public BigDecimal getCurrentPrice() { return currentPrice; }
    public void setCurrentPrice(BigDecimal currentPrice) { this.currentPrice = currentPrice; }

    public LocalDateTime getLastPolled() { return lastPolled; }
    public void setLastPolled(LocalDateTime lastPolled) { this.lastPolled = lastPolled; }

    public int getVersion() { return version; }
    public void setVersion(int version) { this.version = version; }


}
