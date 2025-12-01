import java.util.Scanner;

public class p12 {
    
    // Function to find the least recently used page
    static int findLRU(int[] time, int numFrames) {
        int minimum = time[0];
        int pos = 0;
        
        for (int i = 1; i < numFrames; i++) {
            if (time[i] < minimum) {
                minimum = time[i];
                pos = i;
            }
        }
        return pos;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== LRU Page Replacement Algorithm ===\n");
        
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
        int[] time = new int[numFrames]; // To track last used time
        
        for (int i = 0; i < numFrames; i++) {
            frames[i] = -1; // Initialize frames as empty
            time[i] = 0;
        }
        
        int pageFaults = 0;
        int counter = 0;
        
        System.out.println("\n=== Page Replacement Process ===");
        System.out.println("Page\tFrames\t\t\tPage Fault");
        
        for (int i = 0; i < numPages; i++) {
            int page = referenceString[i];
            boolean pageFound = false;
            int pagePosition = -1;
            
            // Check if page already exists in frames
            for (int j = 0; j < numFrames; j++) {
                if (frames[j] == page) {
                    pageFound = true;
                    pagePosition = j;
                    break;
                }
            }
            
            if (!pageFound) {
                // Page fault occurs
                int emptyFrame = -1;
                
                // Check for empty frame
                for (int j = 0; j < numFrames; j++) {
                    if (frames[j] == -1) {
                        emptyFrame = j;
                        break;
                    }
                }
                
                if (emptyFrame != -1) {
                    // Empty frame available
                    frames[emptyFrame] = page;
                    time[emptyFrame] = counter++;
                } else {
                    // Replace LRU page
                    int lruPosition = findLRU(time, numFrames);
                    frames[lruPosition] = page;
                    time[lruPosition] = counter++;
                }
                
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
                // Page hit - update last used time
                time[pagePosition] = counter++;
                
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
