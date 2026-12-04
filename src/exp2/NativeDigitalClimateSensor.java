package exp2;

/**
 * 原生实现类：新型直连数字气候传感器（直接输出标准公制数据）
 */
public class NativeDigitalClimateSensor implements GreenhouseTelemetryTarget {
    private final String deviceId;
    private final double temperatureC;
    private final double humidityPct;
    private final double windSpeedMps;

    public NativeDigitalClimateSensor(
            String deviceId, double temperatureC,
            double humidityPct, double windSpeedMps) {
        this.deviceId = deviceId;
        this.temperatureC = temperatureC;
        this.humidityPct = humidityPct;
        this.windSpeedMps = windSpeedMps;
    }

    @Override
    public String getDeviceId() {
        return deviceId;
    }

    @Override
    public double getTemperatureCelsius() {
        return temperatureC;
    }

    @Override
    public double getHumidityPercent() {
        return humidityPct;
    }

    @Override
    public double getWindSpeedMps() {
        return windSpeedMps;
    }

    @Override
    public String generateStandardReport() {
        return String.format(
                "[%s | 原生直连] 温度: %.1f℃, 湿度: %.1f%%, 风速: %.2f m/s",
                deviceId, temperatureC, humidityPct, windSpeedMps);
    }
}
