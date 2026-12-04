package exp3;

/**
 * 抽象策略接口（Strategy）：无人机航线规划与能耗评估策略
 */
public interface FlightRoutingStrategy {
    String getStrategyName();
    FlightPlan planRoute(DeliveryTask task);
}
