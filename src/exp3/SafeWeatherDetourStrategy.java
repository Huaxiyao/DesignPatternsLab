package exp3;

/**
 * 具体策略 3：强风禁飞区安全绕飞策略（适用于恶劣气象与复杂空域）
 */
public class SafeWeatherDetourStrategy implements FlightRoutingStrategy {
    @Override
    public String getStrategyName() {
        return "强风禁飞区安全绕飞策略";
    }

    @Override
    public FlightPlan planRoute(DeliveryTask task) {
        double detourFactor = 1.20 + Math.max(0, task.getWindLevel() - 3) * 0.05;
        double distance = task.getDirectDistanceKm() * detourFactor;
        double speed = Math.max(32.0, 52.0 - task.getWindLevel() * 3.0);
        double minutes = (distance / speed) * 60.0;
        double costPerKm = 2.3 + task.getPayloadKg() * 0.35
                + task.getWindLevel() * 0.22;
        double energyCost = distance * costPerKm;
        double remaining = task.getBatteryPercent() - energyCost;
        boolean feasible = remaining >= 18.0 && task.getWindLevel() <= 7;

        String advisory = feasible
                ? "已规划避风楼宇峡谷绕飞走廊，稳态降速保证抗风姿态稳定。"
                : "当前空域风级或剩余电量超出安全边界，建议暂缓起飞。";
        return new FlightPlan(getStrategyName(), distance, speed, minutes,
                energyCost, remaining, feasible, advisory);
    }
}
