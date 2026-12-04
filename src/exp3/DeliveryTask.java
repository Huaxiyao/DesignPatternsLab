package exp3;

/**
 * 配送任务值对象（不可变）
 */
public class DeliveryTask {
    private final String taskId;
    private final String cargoName;
    private final double directDistanceKm;
    private final double payloadKg;
    private final int windLevel;
    private final double batteryPercent;

    public DeliveryTask(
            String taskId, String cargoName, double directDistanceKm,
            double payloadKg, int windLevel, double batteryPercent) {
        this.taskId = taskId;
        this.cargoName = cargoName;
        this.directDistanceKm = directDistanceKm;
        this.payloadKg = payloadKg;
        this.windLevel = windLevel;
        this.batteryPercent = batteryPercent;
    }

    public String getTaskId() { return taskId; }
    public String getCargoName() { return cargoName; }
    public double getDirectDistanceKm() { return directDistanceKm; }
    public double getPayloadKg() { return payloadKg; }
    public int getWindLevel() { return windLevel; }
    public double getBatteryPercent() { return batteryPercent; }
}
