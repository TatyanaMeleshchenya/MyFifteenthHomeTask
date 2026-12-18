package my_eleventh_home_task;

import java.util.Scanner;

public class Main {public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    PasswordChecker checker = new PasswordChecker();

    try {
        System.out.print("Введите минимальную длину пароля: ");
        int minLength = Integer.parseInt(scanner.nextLine());
        checker.setMinLength(minLength);

        System.out.print("Введите максимальное количество повторений одного символа подряд: ");
        int maxRepeats = Integer.parseInt(scanner.nextLine());
        checker.setMaxRepeats(maxRepeats);
    } catch (NumberFormatException e) {
        System.out.println("Ошибка: введено некорректное число.");
        scanner.close();
        return;
    } catch (IllegalArgumentException e) {
        System.out.println("Ошибка в настройках: " + e.getMessage());
        scanner.close();
        return;
    }

    System.out.println("Теперь вводите пароли для проверки (введите 'end' для завершения):");

    while (true) {
        String input = scanner.nextLine();
        if ("end".equalsIgnoreCase(input)) {
            break;
        }

        try {
            boolean result = checker.verify(input);
            System.out.println(result ? "Пароль надёжный" : "Пароль ненадёжный");
        } catch (IllegalStateException e) {
            System.out.println("Ошибка состояния: " + e.getMessage());
            break;
        }
    }

    scanner.close();
}
}
