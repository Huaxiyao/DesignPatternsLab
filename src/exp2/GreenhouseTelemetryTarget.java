package exp2;

/**
 * 目标接口（Target）：智慧农业温室云控平台统一公制环境数据接口
 */
public interface GreenhouseTelemetryTarget {
    String getDeviceId();
    double getTemperatureCelsius();
    double getHumidityPercent();
    double getWindSpeedMps();
    String generateStandardReport();
}
