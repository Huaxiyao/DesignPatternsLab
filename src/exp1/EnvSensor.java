package exp1;

/**
 * 抽象产品 B：外部环境监测仪接口
 */
public interface EnvSensor {
    String getSensorName();
    String getOperatingRange();
    String collectTelemetry();
}
