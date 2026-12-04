package exp1;

/**
 * 具体产品 B2：深海高压声呐监测仪
 */
public class DeepSeaSonarPressureSensor implements EnvSensor {
    @Override
    public String getSensorName() {
        return "DS-110 深海高压声呐监测仪";
    }

    @Override
    public String getOperatingRange() {
        return "0 ~ 115 MPa，水下 11000m 耐压";
    }

    @Override
    public String collectTelemetry() {
        return "外压 108.6 MPa，水温 2.1℃，热液喷口声呐成像清晰。";
    }
}
