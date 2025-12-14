package lab8;

import java.util.Scanner;

public class FactoryDemo {
    public static void main(String[] args) {
        Robot r1 = new Robot("RX-100", 80, "Active");
        Robot r2 = new Robot("ZX-42", 40, "Active");

        System.out.println("Initial robots:");
        r1.displayRobotInfo();
        r2.displayRobotInfo();
        System.out.println();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an amount of battery to consume for RX-100: ");
        int consumeAmount = sc.nextInt();

        if (r1.isBatteryEnough(consumeAmount)) {
            r1.consumeBattery(consumeAmount);
            System.out.println("Battery consumption succeeded.");
        } else {
            System.out.println("Not enough battery. Consumption failed.");
        }

        r1.displayRobotInfo();
        System.out.println();

        System.out.print("Enter an amount of battery to charge RX-100: ");
        int chargeAmount = sc.nextInt();
        r1.chargeBattery(chargeAmount);
        r1.displayRobotInfo();
        System.out.println();

        Task t1 = new Task("Welding", 20);
        Task t2 = new Task("Painting", 35);

        System.out.println("Checking if RX-100 has enough energy for Welding:");
        System.out.println("Has enough? " + r1.isBatteryEnough(t1.getEnergyCost()));
        System.out.println("Checking if RX-100 has enough energy for Painting:");
        System.out.println("Has enough? " + r1.isBatteryEnough(t2.getEnergyCost()));
        System.out.println();

        System.out.println("Task descriptions:");
        t1.describeTask();
        t2.describeTask();
        System.out.println();

        System.out.println("Before performing a task:");
        r1.displayRobotInfo();

        r1.performTask(t1);

        System.out.println("After performing a task:");
        r1.displayRobotInfo();
        System.out.println();

        Task t3 = new Task("Assembly", 5);
        Task t4 = new Task("Quality Check", 10);

        TaskBatch batch = new TaskBatch();
        batch.addTask(t1);
        batch.addTask(t3);
        batch.addTask(t4);

        batch.printBatchInfo();
        int totalCost = batch.getTotalEnergyCost();
        System.out.println("Total energy cost of batch: " + totalCost);
        System.out.println();

        System.out.println("Robot before processing batch:");
        r2.displayRobotInfo();

        r2.performTaskBatch(batch);

        System.out.println("Robot after processing batch:");
        r2.displayRobotInfo();

        sc.close();
    }
}