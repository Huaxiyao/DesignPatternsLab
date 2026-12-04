package exp3;

/**
 * 实验三测试入口：演示不同任务选型及突发强风下的运行时策略动态切换
 */
public class StrategyDemo {
    public static void main(String[] args) {
        System.out.println(">>> 启动城市无人机应急物流航线规划系统 <<<");

        // 场景1：常规应急电源箱，采用低耗续航策略
        DeliveryTask routineTask = new DeliveryTask(
                "UAV-101", "便携应急电源箱", 12.0, 2.0, 2, 92.0);
        DroneMissionPlanner planner =
                new DroneMissionPlanner(new EcoBatterySavingStrategy());
        planner.dispatch(routineTask);

        // 场景2：医疗急救血浆，先按常规低风速采用极限直飞策略
        DeliveryTask emergencyTaskCalm = new DeliveryTask(
                "UAV-202", "冷链急救 O 型血浆", 10.0, 1.5, 3, 95.0);
        planner.setStrategy(new UrgentDirectFlightStrategy());
        planner.dispatch(emergencyTaskCalm);

        // 场景3：起飞前突遇 6 级阵风预警，先评估直飞风险再无缝切换为绕飞策略
        System.out.println("\n[气象中心预警] 空域阵风升至 6 级，重新评估 UAV-202 任务:");
        DeliveryTask emergencyTaskGust = new DeliveryTask(
                "UAV-202", "冷链急救 O 型血浆", 10.0, 1.5, 6, 95.0);
        planner.dispatch(emergencyTaskGust);

        System.out.println("\n[调度器动态切换] 将航线策略切换为强风安全绕飞策略:");
        planner.setStrategy(new SafeWeatherDetourStrategy());
        planner.dispatch(emergencyTaskGust);
    }
}
