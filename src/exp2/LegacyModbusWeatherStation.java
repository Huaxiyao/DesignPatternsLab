package exp2;

/**
 * 适配者类（Adaptee）：老旧工业 Modbus 气象站硬件驱动（不可修改源码）
 * 返回英制单位与键值拼接格式的原始报文
 */
public class LegacyModbusWeatherStation {
    private final String hardwareSerial;
    private final String rawModbusFrame;
    private final boolean linkHealthy;

    public LegacyModbusWeatherStation(
            String hardwareSerial, String rawModbusFrame, boolean linkHealthy) {
        this.hardwareSerial = hardwareSerial;
        this.rawModbusFrame = rawModbusFrame;
        this.linkHealthy = linkHealthy;
    }

    public String getHardwareSerial() {
        return hardwareSerial;
    }

    public boolean isLinkHealthy() {
        return linkHealthy;
    }

    public String readRawModbusFrame() {
        return rawModbusFrame;
    }
}
