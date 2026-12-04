package exp2;

/**
 * 实验二测试入口：演示新旧气象设备在同一智慧农业中控台下的无缝协同
 */
public class AdapterDemo {
    public static void main(String[] args) {
        System.out.println(">>> 启动智慧农业温室中控平台设备巡检 <<<");

        GreenhouseControlCenter center =
                new GreenhouseControlCenter("连栋玻璃示范温室 3 号棚");

        // 1. 注册新型原生数字传感器
        center.registerSensor(new NativeDigitalClimateSensor(
                "DIG-AREA-A01", 24.5, 62.0, 2.30));

        // 2. 适配老旧 Modbus 气象站（正常高温高湿工况：82.4°F -> 28.0°C）
        LegacyModbusWeatherStation legacyStation1 =
                new LegacyModbusWeatherStation(
                        "MODBUS-904",
                        "TEMP_F:82.4;HUM_PCT:68.5;WIND_MPH:11.2;STATUS:OK",
                        true);
        center.registerSensor(new ModbusWeatherAdapter(legacyStation1));

        // 3. 适配老旧 Modbus 气象站（大风预警工况：26.0 mph -> 11.62 m/s）
        LegacyModbusWeatherStation legacyStation2 =
                new LegacyModbusWeatherStation(
                        "MODBUS-907",
                        "TEMP_F:71.6;HUM_PCT:58.0;WIND_MPH:26.0;STATUS:OK",
                        true);
        center.registerSensor(new ModbusWeatherAdapter(legacyStation2));

        // 4. 适配老旧 Modbus 气象站（通信链路断开故障，验证安全降级保护）
        LegacyModbusWeatherStation legacyStation3 =
                new LegacyModbusWeatherStation(
                        "MODBUS-909",
                        "TIMEOUT_ERR_0x04",
                        false);
        center.registerSensor(new ModbusWeatherAdapter(legacyStation3));

        center.runPatrolAndControl();
    }
}
