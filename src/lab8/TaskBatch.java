package lab8;

public class TaskBatch {
    private Task[] tasks;
    private int taskCount;

    public TaskBatch() {
        tasks = new Task[5]; // max batch size
        taskCount = 0;
    }

    public Task[] getTasks() {
        return tasks;
    }

    public int getTaskCount() {
        return taskCount;
    }

    public void addTask(Task t) {
        if (taskCount >= 5) {
            System.out.println("TaskBatch is full. Cannot add more tasks.");
            return;
        }
        tasks[taskCount] = t;
        taskCount++;
    }

    public int getTotalEnergyCost() {
        if (taskCount == 0) {
            System.out.println("No tasks in batch. Total energy cost is 0.");
            return 0;
        }

        int sum = 0;
        for (int i = 0; i < taskCount; i++) {
            sum += tasks[i].getEnergyCost();
        }
        return sum;
    }

    public void printBatchInfo() {
        if (taskCount == 0) {
            System.out.println("TaskBatch is empty. No tasks to display.");
            return;
        }

        System.out.println("TaskBatch contents:");
        for (int i = 0; i < taskCount; i++) {
            System.out.println("- " + tasks[i].getTaskName() +
                    " (Energy cost: " + tasks[i].getEnergyCost() + ")");
        }
    }
}