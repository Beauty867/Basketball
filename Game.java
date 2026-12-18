public class Game {
    static String sport = "Basketball";
    static int games = 0;

    public Game() {
        games++;
    }

    public static String getSport() {
        return sport;
    }

    public String getWinner(Team t1, Team t2) {
        if (t1.getTotalScore() > t2.getTotalScore()) {
            return t1.getName()+ ":o";
        } else if (t2.getTotalScore() > t1.getTotalScore()) {
            return t2.getName()+ ":o";
        } else {
            return "Oh my,Its a tie!";
        }
    }
}
