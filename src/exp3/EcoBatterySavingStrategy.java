package exp3;

/**
 * 具体策略 2：低耗续航巡航策略（适用于常规应急补给物资）
 */
public class EcoBatterySavingStrategy implements FlightRoutingStrategy {
    @Override
    public String getStrategyName() {
        return "低耗续航巡航策略";
    }

    @Override
    public FlightPlan planRoute(DeliveryTask task) {
        double distance = task.getDirectDistanceKm() * 1.06;
        double speed = Math.max(36.0, 48.0 - task.getWindLevel() * 1.5);
        double minutes = (distance / speed) * 60.0;
        double costPerKm = 2.0 + task.getPayloadKg() * 0.30
                + task.getWindLevel() * 0.20;
        double energyCost = distance * costPerKm;
        double remaining = task.getBatteryPercent() - energyCost;
        boolean feasible = remaining >= 20.0 && task.getWindLevel() <= 6;

        String advisory = feasible
                ? "沿低阻顺风经济巡航高度飞行，最大化保留返航电量。"
                : "电量余量低于20%安全线，需先行补能后再起飞。";
        return new FlightPlan(getStrategyName(), distance, speed, minutes,
                energyCost, remaining, feasible, advisory);
    }
}
