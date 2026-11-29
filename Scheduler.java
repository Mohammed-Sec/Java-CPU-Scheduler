/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpuscheduler.scheduler;

import cpuscheduler.model.Process;
import cpuscheduler.model.SchedulingResult;
import java.util.ArrayList;
import java.util.List;

public interface Scheduler {
    String getName();
    SchedulingResult schedule(List<Process> processes, int timeQuantum);

    default List<Process> copyProcesses(List<Process> inputProcesses) {
        List<Process> copies = new ArrayList<>();
        for (Process process : inputProcesses) {
            copies.add(new Process(process));
        }
        return copies;
    }

    default void calculateProcessTimes(Process process, int completionTime) {
        process.remainingTime = 0;
        process.completionTime = completionTime;
        process.turnaroundTime = process.completionTime - process.arrivalTime;
        process.waitingTime = process.turnaroundTime - process.burstTime;
    }
}