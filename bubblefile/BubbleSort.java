import com.opencsv.CSVReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BubbleSort {

    // A simple class to hold just the name and popularity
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
            String[] headers = reader.readNext(); // Read headers
            int popIndex = -1;
            int nameIndex = -1;
            
            // Find which column is "popularity" and which is "track_name"
            for (int i = 0; i < headers.length; i++) {
                if (headers[i].equalsIgnoreCase("popularity")) popIndex = i;
                if (headers[i].equalsIgnoreCase("track_name")) nameIndex = i;
            }

            if (popIndex == -1 || nameIndex == -1) {
                System.out.println("Error: Could not find 'popularity' or 'track_name' column.");
                return;
            }

            String[] nextLine;
            while ((nextLine = reader.readNext()) != null) {
                try {
                    // Extract just the name and popularity
                    String name = nextLine[nameIndex];
                    int pop = Integer.parseInt(nextLine[popIndex].trim());
                    songs.add(new Song(name, pop));
                } catch (NumberFormatException e) {
                    // Skip rows with invalid popularity
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Data loaded (" + songs.size() + " songs). Starting Bubble Sort...");

        // 2. Start the timer
        long startTime = System.nanoTime();

        // 3. THE BUBBLE SORT ALGORITHM
        int n = songs.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (songs.get(j).popularity > songs.get(j + 1).popularity) {
                    // Swap the Song objects
                    Song temp = songs.get(j);
                    songs.set(j, songs.get(j + 1));
                    songs.set(j + 1, temp);
                }
            }
        }

        // 4. Stop the timer
        long endTime = System.nanoTime();
        long durationMs = (endTime - startTime) / 1_000_000;

        System.out.println("Bubble Sort Finished!");
        System.out.println("Time taken: " + durationMs + " milliseconds");

        // 5. SAVE TO EXCEL (CSV)
        String outputFileName = "bubble_sorted.csv";
        try (FileWriter writer = new FileWriter(outputFileName)) {
            // Write the new headers
            writer.write("track_name,popularity\n");
            
            // Write the sorted songs
            for (Song s : songs) {
                // Put quotes around the name in case it has a comma inside it
                writer.write("\"" + s.name + "\"," + s.popularity + "\n");
            }
            System.out.println("Saved sorted list to " + outputFileName);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}