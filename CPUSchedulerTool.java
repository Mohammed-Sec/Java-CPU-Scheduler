/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpuscheduler;

import cpuscheduler.model.Process;
import cpuscheduler.model.SchedulingResult;
import cpuscheduler.scheduler.Scheduler;
import cpuscheduler.scheduler.FCFSScheduler;
import cpuscheduler.scheduler.SJFScheduler;
import cpuscheduler.scheduler.RoundRobinScheduler;
import cpuscheduler.scheduler.PriorityScheduler;
import cpuscheduler.ui.InputHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CPUSchedulerTool {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Process> processList = new ArrayList<>();
        List<SchedulingResult> lastResults = new ArrayList<>();

        System.out.println("Welcome to the CPU Scheduling Tool");

        int choice;
        do {
            System.out.println("\n===== CPU Scheduler Menu =====");
            System.out.println("1. Enter Processes' Info (Pid, BT, AT, Priority)");
            System.out.println("2. Display Processes' Info");
            System.out.println("3. Select and Run Scheduling Algorithm");
            System.out.println("4. Compare two Scheduling Algorithms");
            System.out.println("5. Show Results");
            System.out.println("6. Reset Data");
            System.out.println("7. Exit");

            choice = InputHandler.getValidInt(scanner, "Enter your choice (1-7): ", 1, 7);

            switch (choice) {
                case 1:
                    if (processList.isEmpty()) {
                        processList = InputHandler.collectProcesses(scanner);
                    } else {
                        System.out.println("Data already entered. Please reset data first.");
                    }
                    break;
                case 2:
                    displayProcesses(processList);
                    break;
                case 3:
                    if (processList.isEmpty()) {
                        System.out.println("Error: No processes to schedule. Please choose Option 1 first.");
                    } else {
                        Scheduler scheduler = chooseScheduler(scanner);
                        SchedulingResult result = runScheduler(scheduler, processList, scanner);
                        lastResults.clear();
                        lastResults.add(result);
                        displayResult(result);
                    }
                    break;
                case 4:
                    if (processList.isEmpty()) {
                        System.out.println("Error: No processes to compare. Please choose Option 1 first.");
                    } else {
                        System.out.println("\nSelect the first algorithm:");
                        Scheduler firstScheduler = chooseScheduler(scanner);

                        System.out.println("\nSelect the second algorithm:");
                        Scheduler secondScheduler = chooseScheduler(scanner);
                        while (secondScheduler.getName().equals(firstScheduler.getName())) {
                            System.out.println("Please choose a different algorithm.");
                            secondScheduler = chooseScheduler(scanner);
                        }

                        SchedulingResult firstResult = runScheduler(firstScheduler, processList, scanner);
                        SchedulingResult secondResult = runScheduler(secondScheduler, processList, scanner);

                        lastResults.clear();
                        lastResults.add(firstResult);
                        lastResults.add(secondResult);
                        displayComparison(firstResult, secondResult);
                    }
                    break;
                case 5:
                    if (lastResults.isEmpty()) {
                        System.out.println("No results available. Run an algorithm first.");
                    } else {
                        for (SchedulingResult result : lastResults) {
                            displayResult(result);
                        }
                    }
                    break;
                case 6:
                    processList.clear();
                    lastResults.clear();
                    System.out.println("Data and results reset successfully.");
                    break;
                case 7:
                    System.out.println("Exiting Program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1-7.");
            }
        } while (choice != 7);

        scanner.close();
    }

    private static Scheduler chooseScheduler(Scanner scanner) {
        System.out.println("\n===== Choose Scheduling Algorithm =====");
        System.out.println("1. FCFS (First Come, First Served)");
        System.out.println("2. SJF (Shortest Job First)");
        System.out.println("3. Round Robin");
        System.out.println("4. Priority Scheduling");

        int choice = InputHandler.getValidInt(scanner, "Choose an algorithm (1-4): ", 1, 4);

        switch (choice) {
            case 1: return new FCFSScheduler();
            case 2: return new SJFScheduler();
            case 3: return new RoundRobinScheduler();
            case 4: return new PriorityScheduler();
            default: throw new IllegalStateException("Unexpected algorithm choice.");
        }
    }

    private static SchedulingResult runScheduler(Scheduler scheduler, List<Process> processes, Scanner scanner) {
        int timeQuantum = 0;
        if (scheduler instanceof RoundRobinScheduler) {
            timeQuantum = InputHandler.getValidInt(scanner, "Enter time quantum (>0): ", 1, 10000);
        }
        return scheduler.schedule(processes, timeQuantum);
    }

    private static void displayProcesses(List<Process> processes) {
        if (processes.isEmpty()) {
            System.out.println("No processes to display. Please enter data first.");
            return;
        }
        System.out.println("\n--- Current Processes ---");
        System.out.printf("| %-5s | %-4s | %-4s | %-8s |%n", "Pid", "AT", "BT", "Priority");
        System.out.println("-------------------------------------");
        for (Process process : processes) {
            System.out.printf("| %-5s | %-4d | %-4d | %-8d |%n", process.pid, process.arrivalTime, process.burstTime, process.priority);
        }
    }

    private static void displayResult(SchedulingResult result) {
        System.out.println("\n--- " + result.getAlgorithmName() + " Scheduling Results ---");
        System.out.printf("| %-5s | %-4s | %-4s | %-4s | %-4s | %-4s |%n", "Pid", "AT", "BT", "CT", "WT", "TAT");
        System.out.println("------------------------------------------");
        for (Process process : result.getProcesses()) {
            System.out.printf("| %-5s | %-4d | %-4d | %-4d | %-4d | %-4d |%n", 
                process.pid, process.arrivalTime, process.burstTime, process.completionTime, process.waitingTime, process.turnaroundTime);
        }
        System.out.println("------------------------------------------");
        System.out.printf("Average Waiting Time (AWT): %.2f ms%n", result.getAverageWaitingTime());
        System.out.printf("Average Turnaround Time (ATAT): %.2f ms%n", result.getAverageTurnaroundTime());
    }

    private static void displayComparison(SchedulingResult first, SchedulingResult second) {
        System.out.println("\n--- Scheduling Algorithm Comparison ---");
        System.out.printf("| %-24s | %-12s | %-14s |%n", "Algorithm", "Average WT", "Average TAT");
        System.out.println("----------------------------------------------------------");
        System.out.printf("| %-24s | %-12.2f | %-14.2f |%n", first.getAlgorithmName(), first.getAverageWaitingTime(), first.getAverageTurnaroundTime());
        System.out.printf("| %-24s | %-12.2f | %-14.2f |%n", second.getAlgorithmName(), second.getAverageWaitingTime(), second.getAverageTurnaroundTime());
        System.out.println("----------------------------------------------------------");
        System.out.println("Detailed results are available using Option 5.");
    }
}