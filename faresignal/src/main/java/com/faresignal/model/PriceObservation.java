package com.faresignal.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "price_observations")

public class PriceObservation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String routeId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private LocalDateTime observedAt;

    @Column(nullable = false)
    private int daysUntilDeparture;

    private String source;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRouteId() { return routeId; }
    public void setRouteId(String routeId) { this.routeId = routeId; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public LocalDateTime getObservedAt() { return observedAt; }
    public void setObservedAt(LocalDateTime observedAt) { this.observedAt = observedAt; }

    public int getDaysUntilDeparture() { return daysUntilDeparture; }
    public void setDaysUntilDeparture(int daysUntilDeparture) { this.daysUntilDeparture = daysUntilDeparture; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    
}
