/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpuscheduler.ui;

import cpuscheduler.model.Process;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InputHandler {
    
    public static int getValidInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Enter a number between " + min + " and " + max);
            } else {
                System.out.println("Invalid input! Enter an integer.");
                scanner.next();
            }
        }
    }

    public static List<Process> collectProcesses(Scanner scanner) {
        List<Process> processes = new ArrayList<>();
        int numberOfProcesses = getValidInt(scanner, "Enter number of processes (1-5): ", 1, 5);

        for (int i = 1; i <= numberOfProcesses; i++) {
            System.out.println("\n--- Entering details for Process P" + i + " ---");
            String pid = "P" + i;
            int arrivalTime = getValidInt(scanner, "Enter Arrival Time (>=0): ", 0, 100000);
            int burstTime = getValidInt(scanner, "Enter Burst Time (>0): ", 1, 100000);
            int priority = getValidInt(scanner, "Enter Priority (>0): ", 1, 10000);
            processes.add(new Process(pid, burstTime, arrivalTime, priority));
        }

        System.out.println("\nSuccessfully added " + processes.size() + " processes.");
        return processes;
    }
}