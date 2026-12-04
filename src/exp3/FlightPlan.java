package exp3;

/**
 * 航线规划结果对象（不可变）
 */
public class FlightPlan {
    private final String strategyName;
    private final double routeDistanceKm;
    private final double cruiseSpeedKmh;
    private final double estimatedMinutes;
    private final double energyCostPercent;
    private final double remainingBatteryPercent;
    private final boolean feasible;
    private final String advisory;

    public FlightPlan(
            String strategyName, double routeDistanceKm,
            double cruiseSpeedKmh, double estimatedMinutes,
            double energyCostPercent, double remainingBatteryPercent,
            boolean feasible, String advisory) {
        this.strategyName = strategyName;
        this.routeDistanceKm = routeDistanceKm;
        this.cruiseSpeedKmh = cruiseSpeedKmh;
        this.estimatedMinutes = estimatedMinutes;
        this.energyCostPercent = energyCostPercent;
        this.remainingBatteryPercent = remainingBatteryPercent;
        this.feasible = feasible;
        this.advisory = advisory;
    }

    public String getStrategyName() { return strategyName; }
    public double getRouteDistanceKm() { return routeDistanceKm; }
    public double getCruiseSpeedKmh() { return cruiseSpeedKmh; }
    public double getEstimatedMinutes() { return estimatedMinutes; }
    public double getEnergyCostPercent() { return energyCostPercent; }
    public double getRemainingBatteryPercent() {
        return remainingBatteryPercent;
    }
    public boolean isFeasible() { return feasible; }
    public String getAdvisory() { return advisory; }
}
