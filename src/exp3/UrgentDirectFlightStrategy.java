package exp3;

/**
 * 具体策略 1：极限时效直飞策略（适用于医疗急救等高优先级任务）
 */
public class UrgentDirectFlightStrategy implements FlightRoutingStrategy {
    @Override
    public String getStrategyName() {
        return "极限时效直飞策略";
    }

    @Override
    public FlightPlan planRoute(DeliveryTask task) {
        double distance = task.getDirectDistanceKm();
        double speed = Math.max(48.0, 72.0 - task.getWindLevel() * 2.5);
        double minutes = (distance / speed) * 60.0;
        double costPerKm = 3.2 + task.getPayloadKg() * 0.45
                + task.getWindLevel() * 0.35;
        double energyCost = distance * costPerKm;
        double remaining = task.getBatteryPercent() - energyCost;
        boolean feasible = remaining >= 15.0 && task.getWindLevel() <= 5;

        String advisory = feasible
                ? "申请直飞绿色空域通道，全速优先投递。"
                : "风力超限(>5级)或电量余量不足15%，建议切换安全绕飞策略！";
        return new FlightPlan(getStrategyName(), distance, speed, minutes,
                energyCost, remaining, feasible, advisory);
    }
}
