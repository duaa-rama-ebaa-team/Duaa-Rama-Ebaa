package edu.university.cost;


public class DeliveryCostService {
    private DeliveryCostStrategy strategy;

    public DeliveryCostService(DeliveryCostStrategy strategy) {
        setStrategy(strategy);
    }

    public void setStrategy(DeliveryCostStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("Delivery cost strategy cannot be null.");
        }
        this.strategy = strategy;
    }

    public double calculateDeliveryCost(double distanceKm) {
        return strategy.calculateCost(distanceKm);
    }
}
