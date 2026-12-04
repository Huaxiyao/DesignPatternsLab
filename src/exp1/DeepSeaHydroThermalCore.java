package exp1;

/**
 * 具体产品 A2：深海热液温差供能核
 */
public class DeepSeaHydroThermalCore implements EnergyCore {
    @Override
    public String getModelName() {
        return "DH-620 深海热液温差供能核";
    }

    @Override
    public double getRatedOutputKw() {
        return 620.0;
    }

    @Override
    public String supplyPower() {
        return "输出稳定 620.0 kW，已驱动抗压舱内氧氮平衡与除湿系统。";
    }
}
