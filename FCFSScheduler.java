/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpuscheduler.scheduler;

import cpuscheduler.model.Process;
import cpuscheduler.model.SchedulingResult;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FCFSScheduler implements Scheduler {
    @Override
    public String getName() { return "FCFS"; }

    @Override
    public SchedulingResult schedule(List<Process> inputProcesses, int timeQuantum) {
        List<Process> results = copyProcesses(inputProcesses);
        List<Process> order = new ArrayList<>(results);
        order.sort(Comparator.comparingInt(p -> p.arrivalTime));

        int currentTime = 0;
        for (Process process : order) {
            if (currentTime < process.arrivalTime) {
                currentTime = process.arrivalTime;
            }
            currentTime += process.burstTime;
            calculateProcessTimes(process, currentTime);
        }
        return new SchedulingResult(getName(), results);
    }
}