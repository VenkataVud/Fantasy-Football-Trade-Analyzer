public class Player {
    private String name;
    private String position;
    private double fantasyPoints;
    private double standardPoints;
    private int games;

    public Player(String name, String position,
            double standardPoints, double fantasyPoints, int games) {
        this.name = name;
        this.position = position;
        this.standardPoints = standardPoints;
        this.fantasyPoints = fantasyPoints;
        this.games = games;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public double getFantasyPoints() {
        return fantasyPoints;
    }

    public int getGames() {
        return games;
    }

    public double getStandardPoints() {
        return standardPoints;
    }

    public double getAveragePoints() {
        if (games == 0) {
            return 0;
        }
        return fantasyPoints / games;
    }

    // Calculates average points based on the scoring format.
    public double getAveragePoints(int scoring) {
        if (games <= 0) {
            return 0.0;
        }

        if (scoring == 1) {
            return standardPoints / games;
        } else if (scoring == 2) {
            return ((standardPoints + fantasyPoints) / 2.0) / games;
        } else {
            return fantasyPoints / games;
        }
    }
}