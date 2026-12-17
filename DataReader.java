import com.opencsv.CSVReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class DataReader {
    public static void main(String[] args) {
        String csvFile = "train.csv";
        List<Integer> popularityList = new ArrayList<>();

        System.out.println("Reading file... (this might take a few seconds)");

        try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
            String[] nextLine;
            
            // Read the first line (headers) to find which column is "popularity"
            String[] headers = reader.readNext();
            int popIndex = -1;
            
            for (int i = 0; i < headers.length; i++) {
                if (headers[i].equalsIgnoreCase("popularity")) {
                    popIndex = i;
                    break;
                }
            }

            if (popIndex == -1) {
                System.out.println("Error: Could not find a 'popularity' column in the CSV.");
                return;
            }

            System.out.println("Found 'popularity' at column index: " + popIndex);

            // Read every row and extract the popularity number
            while ((nextLine = reader.readNext()) != null) {
                try {
                    int popularity = Integer.parseInt(nextLine[popIndex].trim());
                    popularityList.add(popularity);
                } catch (NumberFormatException e) {
                    // Skip any rows where popularity is empty or not a number
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Success! Extracted " + popularityList.size() + " popularity scores.");
        
        if (popularityList.size() > 10) {
            System.out.println("First 10 values: " + popularityList.subList(0, 10));
        }
    }
}