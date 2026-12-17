import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HeapSort {

    // Simple class to hold the data we want
    static class Song {
        String name;
        int popularity;
        public Song(String name, int popularity) {
            this.name = name;
            this.popularity = popularity;
        }
    }

    public static void main(String[] args) {
        String csvFile = "train.csv";
        List<Song> songs = new ArrayList<>();
        
        System.out.println("Reading file...");

        // 1. Read the data
        try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
            String[] headers = reader.readNext();
            int popIndex = -1, nameIndex = -1;
            
            for (int i = 0; i < headers.length; i++) {
                if (headers[i].equalsIgnoreCase("popularity")) popIndex = i;
                if (headers[i].equalsIgnoreCase("track_name")) nameIndex = i;
            }

            String[] nextLine;
            while ((nextLine = reader.readNext()) != null) {
                try {
                    songs.add(new Song(nextLine[nameIndex], Integer.parseInt(nextLine[popIndex].trim())));
                } catch (NumberFormatException e) { }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Data loaded (" + songs.size() + " songs). Starting Heap Sort...");

        // 2. Start the timer
        long startTime = System.nanoTime();

        // 3. THE HEAP SORT ALGORITHM
        int n = songs.size();

        // Build max heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(songs, n, i);
        }

        // Extract elements from heap one by one
        for (int i = n - 1; i > 0; i--) {
            // Move current root to end
            Song temp = songs.get(0);
            songs.set(0, songs.get(i));
            songs.set(i, temp);

            // Call max heapify on the reduced heap
            heapify(songs, i, 0);
        }

        // 4. Stop the timer
        long endTime = System.nanoTime();
        long durationMs = (endTime - startTime) / 1_000_000;

        System.out.println("Heap Sort Finished!");
        System.out.println("Time taken: " + durationMs + " milliseconds");

        // 5. SAVE TO CSV
        String outputFileName = "heap_sorted.csv";
        try (FileWriter writer = new FileWriter(outputFileName)) {
            writer.write("track_name,popularity\n");
            for (Song s : songs) {
                writer.write("\"" + s.name + "\"," + s.popularity + "\n");
            }
            System.out.println("Saved sorted list to " + outputFileName);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Helper method for Heap Sort
    static void heapify(List<Song> songs, int n, int i) {
        int largest = i; 
        int left = 2 * i + 1; 
        int right = 2 * i + 2; 

        // If left child is larger than root
        if (left < n && songs.get(left).popularity > songs.get(largest).popularity) {
            largest = left;
        }

        // If right child is larger than largest so far
        if (right < n && songs.get(right).popularity > songs.get(largest).popularity) {
            largest = right;
        }

        // If largest is not root
        if (largest != i) {
            Song swap = songs.get(i);
            songs.set(i, songs.get(largest));
            songs.set(largest, swap);

            // Recursively heapify the affected sub-tree
            heapify(songs, n, largest);
        }
    }
}