/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpuscheduler.model;

import java.util.ArrayList;
import java.util.List;

public class SchedulingResult {
    private final String algorithmName;
    private final List<Process> processes;
    private final double averageWaitingTime;
    private final double averageTurnaroundTime;

    public SchedulingResult(String algorithmName, List<Process> processes) {
        this.algorithmName = algorithmName;
        this.processes = new ArrayList<>(processes);

        double totalWaitingTime = 0;
        double totalTurnaroundTime = 0;
        for (Process process : this.processes) {
            totalWaitingTime += process.waitingTime;
            totalTurnaroundTime += process.turnaroundTime;
        }

        if (this.processes.isEmpty()) {
            averageWaitingTime = 0;
            averageTurnaroundTime = 0;
        } else {
            averageWaitingTime = totalWaitingTime / this.processes.size();
            averageTurnaroundTime = totalTurnaroundTime / this.processes.size();
        }
    }

    public String getAlgorithmName() { return algorithmName; }
    public List<Process> getProcesses() { return processes; }
    public double getAverageWaitingTime() { return averageWaitingTime; }
    public double getAverageTurnaroundTime() { return averageTurnaroundTime; }
}