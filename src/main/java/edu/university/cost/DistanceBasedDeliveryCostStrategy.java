package edu.university.cost;


public class DistanceBasedDeliveryCostStrategy implements DeliveryCostStrategy {
    private final double baseFee;
    private final double pricePerKm;

    public DistanceBasedDeliveryCostStrategy(double baseFee, double pricePerKm) {
        if (!Double.isFinite(baseFee) || baseFee < 0
                || !Double.isFinite(pricePerKm) || pricePerKm < 0) {
            throw new IllegalArgumentException("Fees must be finite and non-negative.");
        }
        this.baseFee = baseFee;
        this.pricePerKm = pricePerKm;
    }

    @Override
    public double calculateCost(double distanceKm) {
        if (!Double.isFinite(distanceKm) || distanceKm <= 0) {
            throw new IllegalArgumentException("Distance must be positive and finite.");
        }
        return round(baseFee + distanceKm * pricePerKm);
    }

    private double round(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }
}

