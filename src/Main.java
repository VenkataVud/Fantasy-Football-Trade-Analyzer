import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Player> players = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader("data/player_stats.csv"))) {
            /** this read.readLine() is to ignore the header containing column names */
            reader.readLine();

            String line = reader.readLine();

            while (line != null) {
                String[] data = splitCSV(line);

                String name = data[2];
                String position = data[3];
                int games = Integer.parseInt(data[9]);
                double points = Double.parseDouble(data[data.length - 1]);

                Player player = new Player(name, position, points, games);
                players.add(player);

                line = reader.readLine();
            }

            IO.println("Loaded " + players.size() + " players.");

        } catch (IOException e) {
            IO.println("Error reading CSV file.");
        }
        if (players.isEmpty()) {
            IO.println("No player data available.");
            return;
        }

        IO.println("=== Fantasy Football Trade Analyzer ===");

        double giving = getSideValue(players, "you giving away");
        double receiving = getSideValue(players, "you receiving");

        IO.println();
        IO.println("=== Trade Results ===");

        IO.println(String.format("You Give: %.2f PPG", giving));
        IO.println(String.format("You Receive: %.2f PPG", receiving));

        if (receiving > giving) {
            IO.println("Recommendation: Accept the trade!");
        } else if (giving > receiving) {
            IO.println("Recommendation: Reject the trade!");
        } else {
            IO.println("Recommendation: The trade is even!");
        }
    }

    /**
     * Splits a CSV line into separate values without splitting commas inside
     * quotation marks.
     */
    public static String[] splitCSV(String line) {
        ArrayList<String> values = new ArrayList<>();
        String current = "";
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                values.add(current);
                current = "";
            } else {
                current += c;
            }
        }

        values.add(current);
        return values.toArray(new String[0]);
    }

    // Searches the ArrayList for a player by name.
    public static Player findPlayer(ArrayList<Player> players, String name) {
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);

            if (player.getName().equalsIgnoreCase(name.trim())) {
                return player;
            }
        }

        return null;
    }

    // Gets players on one side of a trade and calculates their total value.
    public static double getSideValue(ArrayList<Player> players, String side) {
        IO.print("How many players are " + side + "? ");
        int count = Integer.parseInt(IO.readln());

        double total = 0;
        int added = 0;

        while (added < count) {
            IO.print("Enter player name: ");
            String name = IO.readln();

            Player player = findPlayer(players, name);

            if (player != null) {
                total += player.getAveragePoints();
                added++;

                IO.println(player.getName() + " added!");
            } else {
                IO.println("Player not found. Try again.");
            }
        }

        return total;
    }

}