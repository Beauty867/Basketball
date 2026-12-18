public class Team {
    private String name;
    private int totalScore;

    public Team(String name) {
        this.name = name;
        this.totalScore = 0;
    }

    public String getName() {
        return name;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public void addPoints(int points) {
        totalScore += points;
    }

    public void displayInfo() {
        System.out.println(name + ": " + totalScore + " points");
    }
}