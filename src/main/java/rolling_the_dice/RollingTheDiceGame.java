package rolling_the_dice;

import java.util.Random;
import java.util.Scanner;

public class RollingTheDiceGame {
    int computerNumber;
    int userNumber = 0;
    int attempts;
    int theBestAttempts;
    Scanner scanner;

    public RollingTheDiceGame(int theBestAttempts, Scanner scanner) {
        this.theBestAttempts = theBestAttempts;
        this.scanner = scanner;
    }

    public GameResult start() {
        Random random = new Random();
        computerNumber = random.nextInt(100) + 1;

        System.out.println("Компьютер загадал число от 1 до 100. Попробуй угадать!");

        while (true) {

            System.out.println("Напиши число от 1 до 100");
            System.out.println("Чтобы узнать количество совершённых попыток используй команду RESULT");

            String userCommand = scanner.nextLine();


            if (userCommand.equalsIgnoreCase("RESULT")) {
                System.out.println("Количество совершённых попыток: " + attempts);
                if (theBestAttempts == Integer.MAX_VALUE) {
                    System.out.println("Лучшая игра пока не состоялась.");
                } else {
                    System.out.println("Количество попыток в лучшей игре: " + theBestAttempts);
                }
                continue;
            }

            try {
                userNumber = Integer.parseInt(userCommand);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка ввода. Введите число от 1 до 100 или RESULT");
                continue;
            }
            if (userNumber < computerNumber) {
                attempts++;
                System.out.println("Я сам в шоке, но, загаданное число больше, брат");
            } else if (userNumber > computerNumber) {
                attempts++;
                System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
            } else {
                attempts++;
                System.out.println("Ты угадал!");
                System.out.println("Количество твоих попыток: " + attempts);
                System.out.println("Загаданное число " + computerNumber);
                return new GameResult(attempts);
            }
        }
    }
}