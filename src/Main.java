import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(
                new FileReader("data/player_stats.csv"))) {

            String header = reader.readLine();
            IO.println("CSV loaded successfully!");
            IO.println(header);

        } catch (IOException e) {
            IO.println("Error reading CSV file.");
        }
    }
}