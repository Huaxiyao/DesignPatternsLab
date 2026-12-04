package exp1;

/**
 * 抽象工厂：科考站生态舱成套装备工厂接口
 */
public interface StationEquipmentFactory {
    String getZoneName();
    EnergyCore createEnergyCore();
    EnvSensor createEnvSensor();
}
