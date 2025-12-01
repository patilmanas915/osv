import java.util.Scanner;

public class p13 {
    
    // Function to find the page that will not be used for the longest time
    static int findOptimal(int[] frames, int[] referenceString, int currentIndex, int numFrames, int numPages) {
        int farthest = currentIndex;
        int replaceIndex = -1;
        
        for (int i = 0; i < numFrames; i++) {
            int j;
            for (j = currentIndex; j < numPages; j++) {
                if (frames[i] == referenceString[j]) {
                    if (j > farthest) {
                        farthest = j;
                        replaceIndex = i;
                    }
                    break;
                }
            }
            
            // If page is never referenced again
            if (j == numPages) {
                return i;
            }
        }
        
        // If all pages will be used, return the one used farthest in future
        return (replaceIndex == -1) ? 0 : replaceIndex;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== Optimal Page Replacement Algorithm ===\n");
        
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
                } else {
                    // Replace optimal page
                    int optimalPosition = findOptimal(frames, referenceString, i + 1, numFrames, numPages);
                    frames[optimalPosition] = page;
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
