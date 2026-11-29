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
                double standardPoints = Double.parseDouble(data[data.length - 2]);
                double pprPoints = Double.parseDouble(data[data.length - 1]);

                Player player = new Player(name, position, standardPoints, pprPoints, games);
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
        int scoring = getScoringFormat();

        ArrayList<Player> selectedPlayers = new ArrayList<>();
        ArrayList<Player> givingPlayers = new ArrayList<>();
        ArrayList<Player> receivingPlayers = new ArrayList<>();

        double giving = getSideValue(players, "you giving away",
                selectedPlayers, givingPlayers, scoring);

        double receiving = getSideValue(players, "you receiving",
                selectedPlayers, receivingPlayers, scoring);
        IO.println();
        IO.println("=== Trade Results ===");

        IO.println("You Give:");
        printPlayers(givingPlayers, scoring);
        IO.println(String.format("Total: %.2f PPG", giving));

        IO.println();

        IO.println("You Receive:");
        printPlayers(receivingPlayers, scoring);
        IO.println(String.format("Total: %.2f PPG", receiving));

        if (receiving > giving) {
            IO.println("Recommendation: Accept the trade!");
        } else if (giving > receiving) {
            IO.println("Recommendation: Reject the trade!");
        } else {
            IO.println("Recommendation: The trade is even!");
        }
    }

    /** Lets the user choose a fantasy scoring format. */
    public static int getScoringFormat() {
        while (true) {
            IO.println("Choose a scoring format:");
            IO.println("1. Standard");
            IO.println("2. Half-PPR");
            IO.println("3. Full-PPR");

            IO.print("Enter your choice: ");
            String choice = IO.readln();

            if (choice.equals("1")) {
                return 1;
            } else if (choice.equals("2")) {
                return 2;
            } else if (choice.equals("3")) {
                return 3;
            } else {
                IO.println("Invalid choice. Try again.");
            }
        }
    }

    /** Displays each player's name, position, and average fantasy points. */
    public static void printPlayers(ArrayList<Player> sidePlayers, int scoring) {
        for (int i = 0; i < sidePlayers.size(); i++) {
            Player player = sidePlayers.get(i);

            IO.println(String.format("%s (%s): %.2f PPG",
                    player.getName(),
                    player.getPosition(),
                    player.getAveragePoints(scoring)));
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

    /** Removes punctuation and spaces to make player names easier to match. */
    public static String cleanName(String name) {
        String cleaned = name.toLowerCase().trim();

        cleaned = cleaned.replace("'", "");
        cleaned = cleaned.replace(".", "");
        cleaned = cleaned.replace(" ", "");
        cleaned = cleaned.replace("-", "");

        if (cleaned.endsWith("jr")) {
            cleaned = cleaned.substring(0, cleaned.length() - 2);
        }

        return cleaned;
    }

    /** Searches the ArrayList for a player by name. */
    public static Player findPlayer(ArrayList<Player> players, String name) {
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);

            if (cleanName(player.getName()).equals(cleanName(name))) {
                return player;
            }
        }

        return null;
    }

    /** Keeps asking until the user enters a valid number of players. */
    public static int getPlayerCount(String side) {
        while (true) {
            IO.print("How many players are " + side + "? ");
            String input = IO.readln();

            try {
                int count = Integer.parseInt(input);

                if (count > 0 && count <= 10) {
                    return count;
                } else {
                    IO.println("Please enter a number between 1 and 10.");
                }
            } catch (NumberFormatException e) {
                IO.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    /** Gets players on one side of a trade and calculates their total value. */
    public static double getSideValue(ArrayList<Player> players, String side,
            ArrayList<Player> selectedPlayers, ArrayList<Player> sidePlayers,
            int scoring) {
        int count = getPlayerCount(side);

        double total = 0;
        int added = 0;

        while (added < count) {
            IO.print("Enter player name: ");
            String name = IO.readln();

            Player player = findPlayer(players, name);

            if (player == null) {
                IO.println("Player not found. Try again.");
            } else if (selectedPlayers.contains(player)) {
                IO.println("Player already selected. Try another.");
            } else {
                selectedPlayers.add(player);
                sidePlayers.add(player);
                total += player.getAveragePoints(scoring);
                added++;

                IO.println(player.getName() + " added!");
            }
        }

        return total;
    }

}