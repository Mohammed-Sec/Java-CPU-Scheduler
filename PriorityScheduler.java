/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpuscheduler.scheduler;

import cpuscheduler.model.Process;
import cpuscheduler.model.SchedulingResult;
import java.util.ArrayList;
import java.util.List;

public class PriorityScheduler implements Scheduler {
    @Override
    public String getName() { return "Priority"; }

    @Override
    public SchedulingResult schedule(List<Process> inputProcesses, int timeQuantum) {
        List<Process> results = copyProcesses(inputProcesses);
        List<Process> pending = new ArrayList<>(results);
        int currentTime = 0;

        while (!pending.isEmpty()) {
            Process selected = null;
            for (Process process : pending) {
                if (process.arrivalTime <= currentTime) {
                    if (selected == null || process.priority < selected.priority || 
                       (process.priority == selected.priority && process.arrivalTime < selected.arrivalTime)) {
                        selected = process;
                    }
                }
            }

            if (selected == null) {
                int nextArrival = Integer.MAX_VALUE;
                for (Process process : pending) {
                    if (process.arrivalTime < nextArrival) {
                        nextArrival = process.arrivalTime;
                    }
                }
                currentTime = nextArrival;
                continue;
            }

            currentTime += selected.burstTime;
            calculateProcessTimes(selected, currentTime);
            pending.remove(selected);
        }
        return new SchedulingResult(getName(), results);
    }
}