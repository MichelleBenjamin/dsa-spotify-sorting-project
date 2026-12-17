
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.List;

public class BinarySearch {

    // --- THE BINARY SEARCH ALGORITHM ---
    // Returns the index of the target if found, otherwise -1
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Check if target is present at mid
            if (arr[mid] == target) {
                return mid;
            }

            // If target is greater, ignore left half
            if (arr[mid] < target) {
                left = mid + 1;
            } 
            // If target is smaller, ignore right half
            else {
                right = mid - 1;
            }
        }
        // Element was not present
        return -1;
    }
    // --- END OF ALGORITHM ---

    public static void main(String[] args) {
        // We use the quick_sorted.csv file you generated earlier
        String sortedFile = "quick_sorted.csv"; 
        List<Integer> list = new ArrayList<>();

        System.out.println("Reading sorted data from " + sortedFile + "...");

        // 1. Read the sorted file into an array
        try (BufferedReader br = new BufferedReader(new FileReader(sortedFile))) {
            String line;
            br.readLine(); // Skip the header ("Popularity")
            while ((line = br.readLine()) != null) {
                try {
                    list.add(Integer.parseInt(line.trim()));
                } catch (NumberFormatException e) { }
            }
        } catch (Exception e) {
            System.out.println("Error reading file. Make sure quick_sorted.csv exists!");
            e.printStackTrace();
            return;
        }

        // Convert list to array
        int[] arr = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);
        }

        System.out.println("Data loaded: " + arr.length + " elements.");

        // 2. Choose a target to search for
        // Let's search for a high popularity score. 
        // (The last elements in the array are 100s because it's sorted)
        int target = 100; 
        System.out.println("Searching for target: " + target);

        // 3. Start the timer
        long startTime = System.nanoTime();

        // 4. Run Binary Search
        int resultIndex = binarySearch(arr, target);

        // 5. Stop the timer
        long endTime = System.nanoTime();
        long durationMs = (endTime - startTime) / 1_000_000;

        // 6. Print Results
        if (resultIndex != -1) {
            System.out.println("Target " + target + " found at index: " + resultIndex);
        } else {
            System.out.println("Target " + target + " not found in the dataset.");
        }
        System.out.println("Time taken for Binary Search: " + durationMs + " milliseconds (or " + (endTime - startTime) + " nanoseconds)");
    }
}
