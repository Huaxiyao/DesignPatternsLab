package exp2;

import java.util.HashMap;
import java.util.Map;

/**
 * 对象适配器（Adapter）：将老旧 Modbus 气象站适配为标准公制遥测目标接口
 */
public class ModbusWeatherAdapter implements GreenhouseTelemetryTarget {
    private final LegacyModbusWeatherStation legacyStation;

    public ModbusWeatherAdapter(LegacyModbusWeatherStation legacyStation) {
        if (legacyStation == null) {
            throw new IllegalArgumentException("适配者气象站实例不能为空");
        }
        this.legacyStation = legacyStation;
    }

    @Override
    public String getDeviceId() {
        return "ADAPTED-" + legacyStation.getHardwareSerial();
    }

    @Override
    public double getTemperatureCelsius() {
        double tempF = parseField("TEMP_F", 32.0);
        return Math.round(((tempF - 32.0) * 5.0 / 9.0) * 100.0) / 100.0;
    }

    @Override
    public double getHumidityPercent() {
        return Math.round(parseField("HUM_PCT", 0.0) * 100.0) / 100.0;
    }

    @Override
    public double getWindSpeedMps() {
        double windMph = parseField("WIND_MPH", 0.0);
        return Math.round((windMph * 0.44704) * 100.0) / 100.0;
    }

    @Override
    public String generateStandardReport() {
        if (!legacyStation.isLinkHealthy()) {
            return String.format(
                    "[%s] 通信链路异常，已启用安全降级保护（原始帧: %s）",
                    getDeviceId(), legacyStation.readRawModbusFrame());
        }
        return String.format(
                "[%s | 协议适配] 温度: %.1f℃, 湿度: %.1f%%, 风速: %.2f m/s",
                getDeviceId(), getTemperatureCelsius(),
                getHumidityPercent(), getWindSpeedMps());
    }

    private double parseField(String key, double fallback) {
        if (!legacyStation.isLinkHealthy()) {
            return fallback;
        }
        Map<String, String> kvMap = parseRawFrame();
        String val = kvMap.get(key);
        if (val == null) {
            return fallback;
        }
        try {
            return Double.parseDouble(val);
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    private Map<String, String> parseRawFrame() {
        Map<String, String> map = new HashMap<>();
        String frame = legacyStation.readRawModbusFrame();
        if (frame == null || frame.isEmpty()) {
            return map;
        }
        for (String pair : frame.split(";")) {
            String[] kv = pair.split(":");
            if (kv.length == 2) {
                map.put(kv[0].trim(), kv[1].trim());
            }
        }
        return map;
    }
}
