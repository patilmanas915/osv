import java.util.Scanner;

public class p8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== Round Robin Scheduling Algorithm ===\n");
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        
        int[] pid = new int[n];
        int[] arrivalTime = new int[n];
        int[] burstTime = new int[n];
        int[] remainingTime = new int[n];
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
            remainingTime[i] = burstTime[i];
        }
        
        System.out.print("\nEnter time quantum: ");
        int timeQuantum = sc.nextInt();
        
        int currentTime = 0;
        int completed = 0;
        boolean done;
        
        System.out.println("\n=== Gantt Chart ===");
        
        // Round Robin Scheduling
        while (completed < n) {
            done = true;
            
            for (int i = 0; i < n; i++) {
                if (remainingTime[i] > 0 && arrivalTime[i] <= currentTime) {
                    done = false;
                    
                    if (remainingTime[i] > timeQuantum) {
                        System.out.print("P" + pid[i] + "(" + currentTime + "-" + (currentTime + timeQuantum) + ") ");
                        currentTime += timeQuantum;
                        remainingTime[i] -= timeQuantum;
                    } else {
                        System.out.print("P" + pid[i] + "(" + currentTime + "-" + (currentTime + remainingTime[i]) + ") ");
                        currentTime += remainingTime[i];
                        finishTime[i] = currentTime;
                        remainingTime[i] = 0;
                        completed++;
                    }
                }
            }
            
            if (done) {
                currentTime++;
            }
        }
        
        // Calculate turnaround time and waiting time
        for (int i = 0; i < n; i++) {
            turnaroundTime[i] = finishTime[i] - arrivalTime[i];
            waitingTime[i] = turnaroundTime[i] - burstTime[i];
        }
        
        // Display results
        System.out.println("\n\n=== Round Robin Scheduling Results ===");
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
