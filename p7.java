import java.util.Scanner;

public class p7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== SJF (Shortest Job First) Scheduling Algorithm ===\n");
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        
        int[] pid = new int[n];
        int[] arrivalTime = new int[n];
        int[] burstTime = new int[n];
        int[] finishTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] waitingTime = new int[n];
        boolean[] completed = new boolean[n];
        
        // Input process details
        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.print("Enter arrival time for Process " + (i + 1) + ": ");
            arrivalTime[i] = sc.nextInt();
            System.out.print("Enter burst time for Process " + (i + 1) + ": ");
            burstTime[i] = sc.nextInt();
            completed[i] = false;
        }
        
        int currentTime = 0;
        int completedCount = 0;
        
        // SJF Scheduling (Non-preemptive)
        while (completedCount < n) {
            int idx = -1;
            int minBurst = Integer.MAX_VALUE;
            
            // Find process with shortest burst time that has arrived
            for (int i = 0; i < n; i++) {
                if (!completed[i] && arrivalTime[i] <= currentTime && burstTime[i] < minBurst) {
                    minBurst = burstTime[i];
                    idx = i;
                }
            }
            
            if (idx == -1) {
                // No process available, move time forward
                currentTime++;
            } else {
                // Execute the process
                finishTime[idx] = currentTime + burstTime[idx];
                turnaroundTime[idx] = finishTime[idx] - arrivalTime[idx];
                waitingTime[idx] = turnaroundTime[idx] - burstTime[idx];
                completed[idx] = true;
                currentTime = finishTime[idx];
                completedCount++;
            }
        }
        
        // Display results
        System.out.println("\n=== SJF Scheduling Results ===");
        System.out.println("Process\tArrival\tBurst\tFinish\tTurnaround\tWaiting");
        
        double totalTAT = 0, totalWT = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("P" + pid[i] + "\t" + arrivalTime[i] + "\t" + 
                             burstTime[i] + "\t" + finishTime[i] + "\t" + 
                             turnaroundTime[i] + "\t\t" + waitingTime[i]);
            totalTAT += turnaroundTime[i];
            totalWT += waitingTime[i];
        }
        
        System.out.println("\nAverage Turnaround Time: " + (totalTAT / n));
        System.out.println("Average Waiting Time: " + (totalWT / n));
        
        sc.close();
    }
}
