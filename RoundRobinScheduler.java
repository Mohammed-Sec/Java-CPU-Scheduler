/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpuscheduler.scheduler;

import cpuscheduler.model.Process;
import cpuscheduler.model.SchedulingResult;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Queue;

public class RoundRobinScheduler implements Scheduler {
    @Override
    public String getName() { return "Round Robin"; }

    @Override
    public SchedulingResult schedule(List<Process> inputProcesses, int timeQuantum) {
        if (timeQuantum <= 0) {
            throw new IllegalArgumentException("Time quantum must be greater than zero.");
        }

        List<Process> results = copyProcesses(inputProcesses);
        List<Process> arrivalOrder = new ArrayList<>(results);
        arrivalOrder.sort(Comparator.comparingInt(p -> p.arrivalTime));

        Queue<Process> readyQueue = new ArrayDeque<>();
        int currentTime = 0;
        int nextProcess = 0;
        int completedProcesses = 0;

        while (completedProcesses < results.size()) {
            if (readyQueue.isEmpty() && nextProcess < arrivalOrder.size()) {
                if (currentTime < arrivalOrder.get(nextProcess).arrivalTime) {
                    currentTime = arrivalOrder.get(nextProcess).arrivalTime;
                }
                while (nextProcess < arrivalOrder.size() && arrivalOrder.get(nextProcess).arrivalTime <= currentTime) {
                    readyQueue.add(arrivalOrder.get(nextProcess));
                    nextProcess++;
                }
            }

            Process process = readyQueue.remove();
            int runTime = Math.min(timeQuantum, process.remainingTime);
            process.remainingTime -= runTime;
            currentTime += runTime;

            while (nextProcess < arrivalOrder.size() && arrivalOrder.get(nextProcess).arrivalTime <= currentTime) {
                readyQueue.add(arrivalOrder.get(nextProcess));
                nextProcess++;
            }

            if (process.remainingTime > 0) {
                readyQueue.add(process);
            } else {
                calculateProcessTimes(process, currentTime);
                completedProcesses++;
            }
        }
        return new SchedulingResult(getName() + " (q=" + timeQuantum + ")", results);
    }
}