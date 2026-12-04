package exp1;

/**
 * 抽象产品 A：生命维持供能核心接口
 */
public interface EnergyCore {
    String getModelName();
    double getRatedOutputKw();
    String supplyPower();
}
