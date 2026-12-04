package exp1;

/**
 * 具体产品 B1：极地超低温冰层监测仪
 */
public class PolarCryoSensor implements EnvSensor {
    @Override
    public String getSensorName() {
        return "PC-90 极地超低温冰层监测仪";
    }

    @Override
    public String getOperatingRange() {
        return "-85℃ ~ +10℃，抗12级暴雪";
    }

    @Override
    public String collectTelemetry() {
        return "外温 -58.4℃，风速 24.6 m/s，冰盖位移正常(0.2 mm/h)。";
    }
}
