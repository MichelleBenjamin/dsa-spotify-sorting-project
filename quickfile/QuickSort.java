import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class QuickSort {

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

        System.out.println("Data loaded (" + songs.size() + " songs). Starting Quick Sort...");

        // 2. Start the timer
        long startTime = System.nanoTime();

        // 3. THE QUICK SORT ALGORITHM
        quickSort(songs, 0, songs.size() - 1);

        // 4. Stop the timer
        long endTime = System.nanoTime();
        long durationMs = (endTime - startTime) / 1_000_000;

        System.out.println("Quick Sort Finished!");
        System.out.println("Time taken: " + durationMs + " milliseconds");

        // 5. SAVE TO CSV
        String outputFileName = "quick_sorted.csv";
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

    // --- UPDATED QUICK SORT (HOARE PARTITION) ---
    
    static void quickSort(List<Song> songs, int low, int high) {
        if (low < high) {
            int pi = partition(songs, low, high);
            quickSort(songs, low, pi);       // Notice: pi, not pi-1
            quickSort(songs, pi + 1, high);
        }
    }

    static int partition(List<Song> songs, int low, int high) {
        int pivot = songs.get(low).popularity;
        int i = low - 1;
        int j = high + 1;

        while (true) {
            // Find leftmost element greater than or equal to pivot
            do {
                i++;
            } while (songs.get(i).popularity < pivot);

            // Find rightmost element smaller than or equal to pivot
            do {
                j--;
            } while (songs.get(j).popularity > pivot);

            // If two pointers met
            if (i >= j) {
                return j;
            }

            // Swap songs[i] and songs[j]
            Song temp = songs.get(i);
            songs.set(i, songs.get(j));
            songs.set(j, temp);
        }
    }
}