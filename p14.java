import java.util.Scanner;

public class p14 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== Banker's Algorithm for Deadlock Avoidance ===\n");
        
        System.out.print("Enter number of processes: ");
        int numProcesses = sc.nextInt();
        
        System.out.print("Enter number of resource types: ");
        int numResources = sc.nextInt();
        
        // Allocation Matrix
        int[][] allocation = new int[numProcesses][numResources];
        System.out.println("\nEnter Allocation Matrix:");
        for (int i = 0; i < numProcesses; i++) {
            System.out.println("Process P" + i + ":");
            for (int j = 0; j < numResources; j++) {
                allocation[i][j] = sc.nextInt();
            }
        }
        
        // Maximum Matrix
        int[][] max = new int[numProcesses][numResources];
        System.out.println("\nEnter Maximum Matrix:");
        for (int i = 0; i < numProcesses; i++) {
            System.out.println("Process P" + i + ":");
            for (int j = 0; j < numResources; j++) {
                max[i][j] = sc.nextInt();
            }
        }
        
        // Available Resources
        int[] available = new int[numResources];
        System.out.println("\nEnter Available Resources:");
        for (int i = 0; i < numResources; i++) {
            available[i] = sc.nextInt();
        }
        
        // Calculate Need Matrix
        int[][] need = new int[numProcesses][numResources];
        for (int i = 0; i < numProcesses; i++) {
            for (int j = 0; j < numResources; j++) {
                need[i][j] = max[i][j] - allocation[i][j];
            }
        }
        
        // Display matrices
        System.out.println("\n=== Current State ===");
        System.out.println("\nAllocation Matrix:");
        printMatrix(allocation, numProcesses, numResources);
        
        System.out.println("\nMaximum Matrix:");
        printMatrix(max, numProcesses, numResources);
        
        System.out.println("\nNeed Matrix:");
        printMatrix(need, numProcesses, numResources);
        
        System.out.print("\nAvailable Resources: ");
        printArray(available, numResources);
        
        // Apply Banker's Algorithm
        boolean[] finished = new boolean[numProcesses];
        int[] safeSequence = new int[numProcesses];
        int[] work = new int[numResources];
        
        // Initialize work with available resources
        for (int i = 0; i < numResources; i++) {
            work[i] = available[i];
        }
        
        int count = 0;
        
        System.out.println("\n=== Finding Safe Sequence ===");
        
        while (count < numProcesses) {
            boolean found = false;
            
            for (int i = 0; i < numProcesses; i++) {
                if (!finished[i]) {
                    boolean canAllocate = true;
                    
                    // Check if need can be satisfied
                    for (int j = 0; j < numResources; j++) {
                        if (need[i][j] > work[j]) {
                            canAllocate = false;
                            break;
                        }
                    }
                    
                    if (canAllocate) {
                        // Add allocated resources back to work
                        System.out.print("P" + i + " can be allocated. Work: ");
                        for (int j = 0; j < numResources; j++) {
                            work[j] += allocation[i][j];
                        }
                        printArray(work, numResources);
                        
                        safeSequence[count++] = i;
                        finished[i] = true;
                        found = true;
                    }
                }
            }
            
            if (!found) {
                System.out.println("\n=== System is in UNSAFE state! ===");
                System.out.println("Deadlock may occur!");
                sc.close();
                return;
            }
        }
        
        // Display safe sequence
        System.out.println("\n=== System is in SAFE state! ===");
        System.out.print("Safe Sequence: ");
        for (int i = 0; i < numProcesses; i++) {
            System.out.print("P" + safeSequence[i]);
            if (i < numProcesses - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println("\n");
        
        sc.close();
    }
    
    static void printMatrix(int[][] matrix, int rows, int cols) {
        System.out.print("\t");
        for (int j = 0; j < cols; j++) {
            System.out.print("R" + j + "\t");
        }
        System.out.println();
        
        for (int i = 0; i < rows; i++) {
            System.out.print("P" + i + "\t");
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
    
    static void printArray(int[] array, int size) {
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(array[i]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
