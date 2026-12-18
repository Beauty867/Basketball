import java.util.Scanner;

public class Basketball {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the " + Game.getSport() + " game!");

        String name1 = getName(scanner, "Enter Team 1: ");
        String name2 = getName(scanner, "Enter Team 2: ");

        Team team1 = new Team(name1);
        Team team2 = new Team(name2);
        Game game = new Game();

        for (int q = 1; q <= 4; q++) {
            System.out.print(team1.getName() + " quarter " + q + ": ");
            team1.addPoints(getNumber(scanner));

            System.out.print(team2.getName() + " quarter " + q + ": ");
            team2.addPoints(getNumber(scanner));
        }

        System.out.println("\n--- Final Scoreboard ---");
        team1.displayInfo();
        team2.displayInfo();

        String winner = game.getWinner(team1, team2);
        if (winner.equals("Tie")) {
            System.out.println("It's a tie!");
        } else {
            System.out.println("The winner is " + winner + "!");
        }

        scanner.close();
    }

    static int getNumber(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("That's not a number...");
            scanner.next();
        }
        return scanner.nextInt();
    }

    static String getName(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String name = scanner.nextLine().trim();

        while (name.isEmpty()) {
            System.out.println("Please enter a name");
            System.out.print(prompt);
            name = scanner.nextLine().trim();
        }

        return name;
    }
}
