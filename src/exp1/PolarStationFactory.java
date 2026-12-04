package exp1;

/**
 * 具体工厂 1：极地生态舱装备工厂（生产极地产品族）
 */
public class PolarStationFactory implements StationEquipmentFactory {
    @Override
    public String getZoneName() {
        return "南极昆仑冰盖科考站";
    }

    @Override
    public EnergyCore createEnergyCore() {
        return new PolarWindThermalCore();
    }

    @Override
    public EnvSensor createEnvSensor() {
        return new PolarCryoSensor();
    }
}
