package exp2;

import java.util.ArrayList;
import java.util.List;

/**
 * 客户端（Client）：智慧农业温室云控中心，仅面向目标接口统一巡检调度
 */
public class GreenhouseControlCenter {
    private final String greenhouseName;
    private final List<GreenhouseTelemetryTarget> sensors = new ArrayList<>();

    public GreenhouseControlCenter(String greenhouseName) {
        this.greenhouseName = greenhouseName;
    }

    public void registerSensor(GreenhouseTelemetryTarget sensor) {
        sensors.add(sensor);
    }

    public void runPatrolAndControl() {
        System.out.println("=====================================================");
        System.out.println("巡检目标: " + greenhouseName + " (接入设备数: "
                + sensors.size() + ")");
        for (GreenhouseTelemetryTarget s : sensors) {
            System.out.println(s.generateStandardReport());
            System.out.println("  -> 联动决策: " + evaluateAction(s));
        }
    }

    private String evaluateAction(GreenhouseTelemetryTarget s) {
        if (s.generateStandardReport().contains("通信链路异常")) {
            return "设备通信链路离线，暂停自动联动并上报运维告警。";
        }
        if (s.getWindSpeedMps() >= 10.0) {
            return "触发大风预警！自动关闭顶部天窗并加固卷帘。";
        }
        if (s.getTemperatureCelsius() >= 27.5 && s.getHumidityPercent() < 75.0) {
            return "温室高温偏干，开启微雾喷淋与侧窗通风。";
        }
        if (s.getHumidityPercent() < 55.0) {
            return "空气偏干，启动滴灌补水循环。";
        }
        return "温湿风环境指标优良，维持当前恒态运行。";
    }
}
