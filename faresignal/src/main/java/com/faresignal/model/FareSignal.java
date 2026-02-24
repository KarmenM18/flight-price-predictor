
// Defines how fare signal status is structured

package com.faresignal.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fare_signals")

public class FareSignal {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String routeId;

    @Column(nullable = false)
    private String recommendation;

    @Column(precision = 5, scale = 2)
    private BigDecimal confidenceScore;

    @Column(precision = 10, scale = 2)
    private BigDecimal predictedFloor;

    private LocalDateTime generatedAt;

     public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRouteId() { return routeId; }
    public void setRouteId(String routeId) { this.routeId = routeId; }

    public String getRecommendation() { return recommendation; }
    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }

    public BigDecimal getConfidenceScore() { return confidenceScore; }
    public void setConfidenceScore(BigDecimal confidenceScore) { this.confidenceScore = confidenceScore; }

    public BigDecimal getPredictedFloor() { return predictedFloor; }
    public void setPredictedFloor(BigDecimal predictedFloor) { this.predictedFloor = predictedFloor; }

    public LocalDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(LocalDateTime generatedAt) { this.generatedAt = generatedAt; }
}

