package lab8;

public class Robot {
    private String modelName;
    private int batteryLevel;
    private String status; // e.g., "Active" or "Charging"

    public Robot(String modelName, int batteryLevel, String status) {
        this.modelName = modelName;
        this.batteryLevel = batteryLevel;
        this.status = status;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayRobotInfo() {
        System.out.println("Robot: " + modelName +
                " | Battery: " + batteryLevel +
                " | Status: " + status);
    }

    public boolean isBatteryEnough(int requiredAmount) {
        return batteryLevel >= requiredAmount;
    }

    public void consumeBattery(int amount) {
        batteryLevel -= amount;

    }

    public void chargeBattery(int amount) {
        if (amount <= 0) {
            return; // nothing to do
        }

        batteryLevel += amount;

        if (batteryLevel >= 100) {
            status = "Active";
        } else {
            status = "Charging";
        }
    }

    public void performTask(Task t) {
        System.out.println(modelName + " is attempting task: " + t.getTaskName());

        if ("Charging".equals(status)) {
            System.out.println("Cannot perform task while Charging. Task failed.");
            return;
        }

        int cost = t.getEnergyCost();

        if (isBatteryEnough(cost)) {
            consumeBattery(cost);
            System.out.println("Task \"" + t.getTaskName() + "\" completed successfully.");
        } else {
            System.out.println("Not enough battery for this task. Task failed.");
        }
    }

    public void performTaskBatch(TaskBatch batch) {
        if (batch.getTaskCount() == 0) {
            System.out.println("No tasks in the batch. Nothing to process.");
            return;
        }

        int totalCost = batch.getTotalEnergyCost();

        if (!isBatteryEnough(totalCost)) {
            System.out.println("Not enough battery for all tasks in the batch. Aborting.");
            return;
        }

        System.out.println(modelName + " is processing the task batch...");
        Task[] tasks = batch.getTasks();
        for (int i = 0; i < batch.getTaskCount(); i++) {
            Task t = tasks[i];
            performTask(t);
        }

        displayRobotInfo();
    }
}