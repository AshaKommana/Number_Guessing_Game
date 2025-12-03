import java.io.*;
import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) throws Exception {

        System.out.println(Colors.CYAN +
                "============================================\n" +
                "       🎯 NUMBER GUESSING GAME 🎯\n" +
                "============================================" + Colors.RESET);

        System.out.print("Enter your name: ");
        String playerName = sc.nextLine();

        boolean playAgain = true;
        int totalScore = 0;

        while (playAgain) {

            int maxAttempts = 7;
            int maxNumber = 100;

            System.out.println(Colors.PURPLE +
                    "\nChoose Difficulty:\n" +
                    "1️⃣  Easy   (1–50, attempts: 10)\n" +
                    "2️⃣  Medium (1–100, attempts: 7)\n" +
                    "3️⃣  Hard   (1–200, attempts: 5)\n" +
                    "Enter 1/2/3: " + Colors.RESET);

            int level = sc.nextInt();

            if (level == 1) { maxAttempts = 10; maxNumber = 50; }
            else if (level == 3) { maxAttempts = 5; maxNumber = 200; }

            int target = random.nextInt(maxNumber) + 1;
            int attempts = 0;
            boolean guessed = false;

            System.out.println(Colors.BLUE +
                    "\n🔄 New Round Started!" +
                    "\nGuess a number between 1 and " + maxNumber +
                    "\nAttempts allowed: " + maxAttempts + Colors.RESET);

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == target) {
                    System.out.println(Colors.GREEN +
                            "🎉 Correct! You guessed in " + attempts + " attempts." +
                            Colors.RESET);
                    guessed = true;

                    if (attempts <= 3) totalScore += 10;
                    else if (attempts <= 6) totalScore += 7;
                    else totalScore += 3;

                    break;
                } else if (guess > target) {
                    System.out.println(Colors.YELLOW + "Too High!" + Colors.RESET);
                } else {
                    System.out.println(Colors.YELLOW + "Too Low!" + Colors.RESET);
                }
            }

            if (!guessed) {
                System.out.println(Colors.RED +
                        "❌ Out of attempts! The number was " + target +
                        Colors.RESET);
            }

            System.out.println(Colors.CYAN +
                    "⭐ Current Score: " + totalScore + Colors.RESET);

            System.out.print("\nPlay another round? (yes/no): ");
            playAgain = sc.next().equalsIgnoreCase("yes");
        }

        saveLeaderboard(playerName, totalScore);
        showLeaderboard();
    }

    // 🏆 SAVE LEADERBOARD
    static void saveLeaderboard(String name, int score) throws Exception {
        FileWriter fw = new FileWriter("leaderboard.txt", true);
        fw.write(name + " - " + score + "\n");
        fw.close();
    }

    // 📊 DISPLAY LEADERBOARD
    static void showLeaderboard() throws Exception {
        System.out.println(Colors.PURPLE +
                "\n================ LEADERBOARD ================" + Colors.RESET);

        File file = new File("leaderboard.txt");
        if (!file.exists()) {
            System.out.println("No records found!");
            return;
        }

        Scanner reader = new Scanner(file);
        while (reader.hasNextLine()) {
            System.out.println(reader.nextLine());
        }
    }
}

class Colors {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String CYAN = "\u001B[36m";
    public static final String PURPLE = "\u001B[35m";
}

