package my_tweifth_home_task;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> todos = new ArrayList<>(); // список дел (отдельно от меню)

        while (true) {
            // Показываем меню
            System.out.println("\n=== Меню ===");
            System.out.println("0. Выйти из программы");
            System.out.println("1. Добавить дело");
            System.out.println("2. Показать список дел");
            System.out.println("3. Удалить дело по номеру");
            System.out.println("4. Удалить дело по названию");
            System.out.print("Выберите операцию: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 0:
                    System.out.println("Выход из программы.");
                    return; // завершаем main

                case 1: // Добавить дело
                    System.out.print("Введите название дела: ");
                    String task = sc.nextLine();
                    if (todos.contains(task)) {
                        System.out.println("Такое дело уже есть в списке.");
                    } else {
                        todos.add(task);
                        System.out.println("Дело добавлено.");
                    }
                    break;

                case 2: // Показать список
                    // Ничего не делаем — список выведется в конце цикла
                    break;

                case 3: // Удалить по номеру
                    System.out.print("Введите номер дела для удаления: ");
                    int num = Integer.parseInt(sc.nextLine());
                    if (num < 1 || num > todos.size()) {
                        System.out.println("Дела с таким номером нет.");
                    } else {
                        todos.remove(num - 1); // пользователь видит с 1, список с 0
                        System.out.println("Дело удалено.");
                    }
                    break;

                case 4: // Удалить по названию
                    System.out.print("Введите точное название дела: ");
                    String name = sc.nextLine();
                    if (todos.remove(name)) {
                        System.out.println("Дело удалено.");
                    } else {
                        System.out.println("Такого дела нет в списке.");
                    }
                    break;

                default:
                    System.out.println("Неизвестная операция.");
            }

            // После каждой операции выводим пронумерованный список
            System.out.println("\nВаши дела:");
            if (todos.isEmpty()) {
                System.out.println("Список пуст.");
            } else {
                for (int i = 0; i < todos.size(); i++) {
                    System.out.println((i + 1) + ". " + todos.get(i));
                }
            }
        }
    }
}

