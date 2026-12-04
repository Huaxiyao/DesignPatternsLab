package exp1;

/**
 * 具体工厂 2：深海生态舱装备工厂（生产深海产品族）
 */
public class DeepSeaStationFactory implements StationEquipmentFactory {
    @Override
    public String getZoneName() {
        return "马里亚纳深海观测站";
    }

    @Override
    public EnergyCore createEnergyCore() {
        return new DeepSeaHydroThermalCore();
    }

    @Override
    public EnvSensor createEnvSensor() {
        return new DeepSeaSonarPressureSensor();
    }
}
