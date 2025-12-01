import java.util.Scanner;

public class p10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== Preemptive Priority Scheduling Algorithm ===\n");
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        
        int[] pid = new int[n];
        int[] arrivalTime = new int[n];
        int[] burstTime = new int[n];
        int[] remainingTime = new int[n];
        int[] priority = new int[n];
        int[] finishTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] waitingTime = new int[n];
        
        // Input process details
        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.print("Enter arrival time for Process " + (i + 1) + ": ");
            arrivalTime[i] = sc.nextInt();
            System.out.print("Enter burst time for Process " + (i + 1) + ": ");
            burstTime[i] = sc.nextInt();
            System.out.print("Enter priority for Process " + (i + 1) + " (lower number = higher priority): ");
            priority[i] = sc.nextInt();
            remainingTime[i] = burstTime[i];
        }
        
        int currentTime = 0;
        int completed = 0;
        int lastProcess = -1;
        
        System.out.println("\n=== Gantt Chart ===");
        
        // Preemptive Priority Scheduling
        while (completed < n) {
            int idx = -1;
            int highestPriority = Integer.MAX_VALUE;
            
            // Find process with highest priority (lowest priority number) that has arrived
            for (int i = 0; i < n; i++) {
                if (remainingTime[i] > 0 && arrivalTime[i] <= currentTime && priority[i] < highestPriority) {
                    highestPriority = priority[i];
                    idx = i;
                }
            }
            
            if (idx == -1) {
                // No process available, move time forward
                currentTime++;
            } else {
                // Execute the process for 1 time unit
                if (lastProcess != idx && lastProcess != -1) {
                    System.out.print("| ");
                }
                if (lastProcess != idx) {
                    System.out.print("P" + pid[idx] + " ");
                }
                
                remainingTime[idx]--;
                currentTime++;
                lastProcess = idx;
                
                // If process completed
                if (remainingTime[idx] == 0) {
                    finishTime[idx] = currentTime;
                    turnaroundTime[idx] = finishTime[idx] - arrivalTime[idx];
                    waitingTime[idx] = turnaroundTime[idx] - burstTime[idx];
                    completed++;
                }
            }
        }
        
        System.out.println("|\n");
        
        // Display results
        System.out.println("=== Preemptive Priority Scheduling Results ===");
        System.out.println("Process\tArrival\tBurst\tPriority\tFinish\tTurnaround\tWaiting");
        
        double totalTAT = 0, totalWT = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("P" + pid[i] + "\t" + arrivalTime[i] + "\t" + 
                             burstTime[i] + "\t" + priority[i] + "\t\t" +
                             finishTime[i] + "\t" + turnaroundTime[i] + "\t\t" + waitingTime[i]);
            totalTAT += turnaroundTime[i];
            totalWT += waitingTime[i];
        }
        
        System.out.println("\nAverage Turnaround Time: " + (totalTAT / n));
        System.out.println("Average Waiting Time: " + (totalWT / n));
        
        sc.close();
    }
}
