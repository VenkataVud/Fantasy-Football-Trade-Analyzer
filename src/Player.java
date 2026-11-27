public class Player {
    private String name;
    private String position;
    private double fantasyPoints;
    private int games;

    public Player(String name, String position, double fantasyPoints, int games) {
        this.name = name;
        this.position = position;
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

    public double getAveragePoints() {
        if (games == 0) {
            return 0;
        }
        return fantasyPoints / games;
    }
}