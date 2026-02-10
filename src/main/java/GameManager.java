import rolling_the_dice.GameResult;
import rolling_the_dice.RollingTheDiceGame;

import java.util.Scanner;

public class GameManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int theBestAttempts = Integer.MAX_VALUE;

        while (true) {
            RollingTheDiceGame game = new RollingTheDiceGame(theBestAttempts, scanner);
            GameResult result = game.start();
            int attempts = result.getAttempts();

            if (attempts < theBestAttempts) {
                theBestAttempts = attempts;
            }

            System.out.println("Количество попыток в лучшей игре: " + theBestAttempts);

            System.out.println("Хочешь сыграть ещё раз? Начать новую игру: Y. Закончить игру: N");

            String userAnswer = scanner.nextLine();
            if (userAnswer.equalsIgnoreCase("Y")) {
                System.out.println("Продолжаем! Мне нравится твой азарт!");
            } else if (userAnswer.equalsIgnoreCase("N")) {
                System.out.println("Игра закончена!");
                break;
            } else {
                System.out.println("Я не понимаю тебя, брат. Ты, наверное, устал. Отдохни.");
                break;
            }
        }

        scanner.close();
    }
}
