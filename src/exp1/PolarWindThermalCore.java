package exp1;

/**
 * 具体产品 A1：极地风热双模供能核
 */
public class PolarWindThermalCore implements EnergyCore {
    @Override
    public String getModelName() {
        return "PW-450 极地风热双模供能核";
    }

    @Override
    public double getRatedOutputKw() {
        return 450.0;
    }

    @Override
    public String supplyPower() {
        return "输出稳定 450.0 kW，已激活防冻液循环与舱壁保温加热。";
    }
}
