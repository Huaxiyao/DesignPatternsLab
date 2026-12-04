package exp1;

/**
 * 实验一测试入口：演示极地与深海科考站生态舱成套装备装配
 */
public class AbstractFactoryDemo {
    public static void main(String[] args) {
        System.out.println(">>> 启动极端环境科考站生态舱装备装配系统 <<<");

        StationAssembler polarAssembler =
                new StationAssembler(new PolarStationFactory());
        polarAssembler.assembleAndInspect();

        StationAssembler deepSeaAssembler =
                new StationAssembler(new DeepSeaStationFactory());
        deepSeaAssembler.assembleAndInspect();
    }
}
