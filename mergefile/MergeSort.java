import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MergeSort {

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

        System.out.println("Data loaded (" + songs.size() + " songs). Starting Merge Sort...");

        // 2. Start the timer
        long startTime = System.nanoTime();

        // 3. THE MERGE SORT ALGORITHM
        mergeSort(songs, 0, songs.size() - 1);

        // 4. Stop the timer
        long endTime = System.nanoTime();
        long durationMs = (endTime - startTime) / 1_000_000;

        System.out.println("Merge Sort Finished!");
        System.out.println("Time taken: " + durationMs + " milliseconds");

        // 5. SAVE TO CSV
        String outputFileName = "merge_sorted.csv";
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

    // --- MERGE SORT HELPER METHODS ---

    static void mergeSort(List<Song> songs, int left, int right) {
        if (left < right) {
            // Find the middle point
            int mid = left + (right - left) / 2;

            // Sort first and second halves
            mergeSort(songs, left, mid);
            mergeSort(songs, mid + 1, right);

            // Merge the sorted halves
            merge(songs, left, mid, right);
        }
    }

    static void merge(List<Song> songs, int left, int mid, int right) {
        // Find sizes of two sublists to be merged
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Create temp lists
        List<Song> L = new ArrayList<>(n1);
        List<Song> R = new ArrayList<>(n2);

        // Copy data to temp lists
        for (int i = 0; i < n1; ++i) L.add(songs.get(left + i));
        for (int j = 0; j < n2; ++j) R.add(songs.get(mid + 1 + j));

        // Merge the temp lists
        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (L.get(i).popularity <= R.get(j).popularity) {
                songs.set(k, L.get(i));
                i++;
            } else {
                songs.set(k, R.get(j));
                j++;
            }
            k++;
        }

        // Copy remaining elements of L if any
        while (i < n1) {
            songs.set(k, L.get(i));
            i++;
            k++;
        }

        // Copy remaining elements of R if any
        while (j < n2) {
            songs.set(k, R.get(j));
            j++;
            k++;
        }
    }
}