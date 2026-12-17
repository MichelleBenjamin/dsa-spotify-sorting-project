import com.opencsv.CSVReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class BSTSearch {

    // --- 1. Define the Tree Node ---
    static class Node {
        int data;
        Node left, right;

        public Node(int item) {
            data = item;
            left = right = null;
        }
    }

    static Node root;

    // --- 2. Insert method to build the tree ---
    static Node insert(Node root, int key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }
        if (key < root.data) {
            root.left = insert(root.left, key);
        } else if (key > root.data) {
            root.right = insert(root.right, key);
        }
        // If key is equal, we ignore (no duplicates in BST for this test)
        return root;
    }

    // --- 3. Search method ---
    static boolean search(Node root, int key) {
        if (root == null) {
            return false;
        }
        if (root.data == key) {
            return true;
        }
        if (key < root.data) {
            return search(root.left, key);
        }
        return search(root.right, key);
    }

    public static void main(String[] args) {
        String csvFile = "quick_sorted.csv"; 
        List<Integer> dataList = new ArrayList<>();

        // 1. Read the sorted data
        System.out.println("Reading sorted data from " + csvFile + " to build BST...");
        try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
            String[] nextLine;
            reader.readNext(); // Skip header
            
            // Read all rows
            while ((nextLine = reader.readNext()) != null) {
                try {
                    dataList.add(Integer.parseInt(nextLine[0].trim()));
                } catch (NumberFormatException e) {
                    // Skip bad rows
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("Data loaded: " + dataList.size() + " elements. Building BST...");

        // 2. Build the BST
        for (int num : dataList) {
            root = insert(root, num);
        }

        // 3. Choose a target to search for
        int target = 100;
        System.out.println("Searching for target: " + target);

        // 4. Start the timer
        long startTime = System.nanoTime();

        // 5. Run BST Search
        boolean found = search(root, target);

        // 6. Stop the timer
        long endTime = System.nanoTime();
        long durationMs = (endTime - startTime) / 1_000_000;
        long durationNano = (endTime - startTime);

        // 7. Print Results
        if (found) {
            System.out.println("Target " + target + " was FOUND in the BST.");
        } else {
            System.out.println("Target " + target + " was NOT found in the BST.");
        }
        System.out.println("Time taken for BST Search: " + durationMs + " milliseconds (or " + durationNano + " nanoseconds)");
    }
}