import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SelectionSort {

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

        System.out.println("Data loaded (" + songs.size() + " songs). Starting Selection Sort...");

        // 2. Start the timer
        long startTime = System.nanoTime();

        // 3. THE SELECTION SORT ALGORITHM
        int n = songs.size();
        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < n; j++) {
                if (songs.get(j).popularity < songs.get(min_idx).popularity) {
                    min_idx = j;
                }
            }
            // Swap the found minimum element with the first element
            Song temp = songs.get(min_idx);
            songs.set(min_idx, songs.get(i));
            songs.set(i, temp);
        }

        // 4. Stop the timer
        long endTime = System.nanoTime();
        long durationMs = (endTime - startTime) / 1_000_000;

        System.out.println("Selection Sort Finished!");
        System.out.println("Time taken: " + durationMs + " milliseconds");

        // 5. SAVE TO CSV
        String outputFileName = "selection_sorted.csv";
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
}