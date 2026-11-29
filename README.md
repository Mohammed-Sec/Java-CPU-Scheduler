# Java CPU Scheduling Simulator (`CPUSchedulerTool`)

A modular, object-oriented **Operating Systems CPU Scheduling Simulator** built in Java. The tool simulates four classic CPU scheduling algorithms on custom process workloads, supports head-to-head algorithm comparisons on identical datasets, and calculates per-process and system-wide performance metrics via an interactive CLI.

---

## Key Features

- **Interactive 7-Option CLI (`CPUSchedulerTool.java`):**
  1. **Enter Processes' Info:** Input 1 to 5 processes (`P1`–`P5`) with Arrival Time (`AT >= 0`), Burst Time (`BT > 0`), and Priority (`> 0`).
  2. **Display Processes' Info:** View the current workload in a formatted table (`Pid`, `AT`, `BT`, `Priority`).
  3. **Select & Run Scheduling Algorithm:** Execute any of the four supported schedulers and view full timing breakdowns.
  4. **Compare Two Scheduling Algorithms:** Run two distinct algorithms back-to-back on the same process set and view a side-by-side comparison of **Average Waiting Time (`AWT`)** and **Average Turnaround Time (`ATAT`)**.
  5. **Show Results:** Re-display the detailed per-process tables from the most recent single run or comparison.
  6. **Reset Data:** Clear all stored processes and results to test a new workload.
  7. **Exit:** Close the simulator cleanly.
- **Non-Destructive Workload Cloning (`Scheduler.copyProcesses`):** Uses a `Process` copy constructor before every simulation run so comparing multiple algorithms never mutates the original process input list.
- **Validated User Input (`InputHandler.java`):** Enforces type checking and range bounds across all menu selections, process parameters, and Round Robin time quantum values.

---

## Supported Scheduling Algorithms

1. **First-Come, First-Served (`FCFSScheduler.java`):**
   - Non-preemptive policy that sorts processes by Arrival Time (`AT`) and executes them sequentially, advancing the system clock across any CPU idle gaps.
2. **Shortest Job First (`SJFScheduler.java`):**
   - Non-preemptive policy that selects the arrived process with the smallest Burst Time (`BT`), breaking ties by earliest Arrival Time.
3. **Priority Scheduling (`PriorityScheduler.java`):**
   - Non-preemptive policy where a **lower priority number indicates higher priority**, breaking ties by earliest Arrival Time.
4. **Round Robin (`RoundRobinScheduler.java`):**
   - Preemptive time-sliced scheduler backed by an `ArrayDeque` ready queue and a configurable **Time Quantum (`q > 0`)**, enqueuing newly arrived processes as time advances and re-queuing unfinished processes until completion.

---

## Calculated Performance Metrics

For every scheduled process (`Process.java`) and overall run (`SchedulingResult.java`), the simulator computes:
- **Completion Time (`CT`):** Exact timestamp when the process finishes execution.
- **Turnaround Time (`TAT`):** `CT - AT`
- **Waiting Time (`WT`):** `TAT - BT`
- **Average Waiting Time (`AWT`):** Mean waiting time across all processes (in `ms`).
- **Average Turnaround Time (`ATAT`):** Mean turnaround time across all processes (in `ms`).

---

## Modular Architecture

The project is organized into four cohesive Java packages:

    Java-CPU-Scheduler/
    ├── CPUSchedulerTool.java       # Package cpuscheduler: CLI menu loop, execution flow, and formatted tables
    ├── InputHandler.java           # Package cpuscheduler.ui: Integer bounds validation and process collection
    ├── Process.java                # Package cpuscheduler.model: Process attributes, copy constructor, and metrics
    ├── SchedulingResult.java       # Package cpuscheduler.model: Run results container and AWT/ATAT aggregation
    ├── Scheduler.java              # Package cpuscheduler.scheduler: Core interface and shared timing helpers
    ├── FCFSScheduler.java          # Package cpuscheduler.scheduler: First-Come, First-Served implementation
    ├── SJFScheduler.java           # Package cpuscheduler.scheduler: Shortest Job First implementation
    ├── PriorityScheduler.java      # Package cpuscheduler.scheduler: Non-preemptive Priority implementation
    └── RoundRobinScheduler.java    # Package cpuscheduler.scheduler: Preemptive Round Robin implementation

---

## Compilation & Usage

Because the source files declare `cpuscheduler` subpackages (`model`, `scheduler`, `ui`), compile with `-d .` so `javac` automatically generates the matching package folders:

    javac -d . *.java
    java cpuscheduler.CPUSchedulerTool
