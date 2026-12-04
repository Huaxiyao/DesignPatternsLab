package exp3;

/**
 * 环境类（Context）：无人机任务调度器，支持运行时动态切换航线策略
 */
public class DroneMissionPlanner {
    private FlightRoutingStrategy strategy;

    public DroneMissionPlanner(FlightRoutingStrategy strategy) {
        setStrategy(strategy);
    }

    public void setStrategy(FlightRoutingStrategy strategy) {
        if (strategy == null) {
            throw new IllegalArgumentException("航线规划策略不能为空");
        }
        this.strategy = strategy;
    }

    public void dispatch(DeliveryTask task) {
        FlightPlan plan = strategy.planRoute(task);
        System.out.println("-----------------------------------------------------");
        System.out.printf("任务[%s] 物资: %s | 直线: %.1f km | 载重: %.1f kg | "
                        + "风力: %d级 | 初始电量: %.1f%%%n",
                task.getTaskId(), task.getCargoName(),
                task.getDirectDistanceKm(), task.getPayloadKg(),
                task.getWindLevel(), task.getBatteryPercent());
        System.out.printf("采用策略: %s%n", plan.getStrategyName());
        System.out.printf("规划结果: 航程 %.2f km | 巡航 %.1f km/h | "
                        + "耗时 %.1f min | 耗电 %.1f%% | 预计剩余 %.1f%%%n",
                plan.getRouteDistanceKm(), plan.getCruiseSpeedKmh(),
                plan.getEstimatedMinutes(), plan.getEnergyCostPercent(),
                plan.getRemainingBatteryPercent());
        System.out.printf("执飞状态: %s | 调度建议: %s%n",
                plan.isFeasible() ? "准予起飞" : "拦截/需调整",
                plan.getAdvisory());
    }
}
