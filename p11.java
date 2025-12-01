import java.util.Scanner;

public class p11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== FIFO Page Replacement Algorithm ===\n");
        
        System.out.print("Enter number of frames: ");
        int numFrames = sc.nextInt();
        
        System.out.print("Enter number of pages in reference string: ");
        int numPages = sc.nextInt();
        
        int[] referenceString = new int[numPages];
        System.out.println("Enter the reference string:");
        for (int i = 0; i < numPages; i++) {
            referenceString[i] = sc.nextInt();
        }
        
        int[] frames = new int[numFrames];
        for (int i = 0; i < numFrames; i++) {
            frames[i] = -1; // Initialize frames as empty
        }
        
        int pageFaults = 0;
        int nextFrameIndex = 0;
        
        System.out.println("\n=== Page Replacement Process ===");
        System.out.println("Page\tFrames\t\t\tPage Fault");
        
        for (int i = 0; i < numPages; i++) {
            int page = referenceString[i];
            boolean pageFound = false;
            
            // Check if page already exists in frames
            for (int j = 0; j < numFrames; j++) {
                if (frames[j] == page) {
                    pageFound = true;
                    break;
                }
            }
            
            if (!pageFound) {
                // Page fault occurs
                frames[nextFrameIndex] = page;
                nextFrameIndex = (nextFrameIndex + 1) % numFrames;
                pageFaults++;
                
                // Display current state
                System.out.print(page + "\t");
                for (int j = 0; j < numFrames; j++) {
                    if (frames[j] != -1) {
                        System.out.print(frames[j] + " ");
                    } else {
                        System.out.print("- ");
                    }
                }
                System.out.println("\t\tYes");
            } else {
                // Page hit
                System.out.print(page + "\t");
                for (int j = 0; j < numFrames; j++) {
                    if (frames[j] != -1) {
                        System.out.print(frames[j] + " ");
                    } else {
                        System.out.print("- ");
                    }
                }
                System.out.println("\t\tNo");
            }
        }
        
        System.out.println("\n=== Results ===");
        System.out.println("Total Page Faults: " + pageFaults);
        System.out.println("Total Page Hits: " + (numPages - pageFaults));
        System.out.println("Page Fault Rate: " + ((double) pageFaults / numPages * 100) + "%");
        System.out.println("Page Hit Rate: " + ((double) (numPages - pageFaults) / numPages * 100) + "%");
        
        sc.close();
    }
}
