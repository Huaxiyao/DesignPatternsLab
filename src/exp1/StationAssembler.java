package exp1;

/**
 * 客户端装配器：仅依赖抽象工厂与抽象产品接口，保证同族装备协同工作
 */
public class StationAssembler {
    private final StationEquipmentFactory factory;
    private EnergyCore energyCore;
    private EnvSensor envSensor;

    public StationAssembler(StationEquipmentFactory factory) {
        this.factory = factory;
    }

    public void assembleAndInspect() {
        this.energyCore = factory.createEnergyCore();
        this.envSensor = factory.createEnvSensor();

        System.out.println("===================================================");
        System.out.println("科考站点: " + factory.getZoneName());
        System.out.println("供能核心: " + energyCore.getModelName()
                + " (额定 " + energyCore.getRatedOutputKw() + " kW)");
        System.out.println("监测设备: " + envSensor.getSensorName()
                + " [量程: " + envSensor.getOperatingRange() + "]");
        System.out.println("[供能自检] " + energyCore.supplyPower());
        System.out.println("[环境遥测] " + envSensor.collectTelemetry());
        System.out.println("[装配结论] 同环境产品族匹配校验通过，生态舱准予运行。");
    }
}
