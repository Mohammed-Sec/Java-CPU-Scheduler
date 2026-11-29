/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpuscheduler.model;

public class Process {
    public String pid;
    public int arrivalTime;
    public int burstTime;
    public int remainingTime;
    public int priority;
    public int completionTime;
    public int waitingTime;
    public int turnaroundTime;

    public Process(String pid, int burstTime, int arrivalTime, int priority) {
        this.pid = pid;
        this.burstTime = burstTime;
        this.arrivalTime = arrivalTime;
        this.priority = priority;
        this.remainingTime = burstTime;
    }

    public Process(Process other) {
        this.pid = other.pid;
        this.arrivalTime = other.arrivalTime;
        this.burstTime = other.burstTime;
        this.remainingTime = other.remainingTime;
        this.priority = other.priority;
        this.completionTime = other.completionTime;
        this.waitingTime = other.waitingTime;
        this.turnaroundTime = other.turnaroundTime;
    }
}