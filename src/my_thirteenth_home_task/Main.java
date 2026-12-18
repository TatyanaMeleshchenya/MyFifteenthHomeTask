package my_thirteenth_home_task;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<Address, Integer> costPerAddress = new HashMap<>();

        costPerAddress.put(new Address("Россия", "Казань"), 200);
        costPerAddress.put(new Address("Россия", "Москва"), 150);
        costPerAddress.put(new Address("Беларусь", "Минск"), 180);
        costPerAddress.put(new Address("Великобритания", "Лондон"), 300);
        costPerAddress.put(new Address("Казахстан", "Алматы"), 250);

        long totalCost = 0;
        Set<String> uniqueCountries = new HashSet<>();

        while (true) {
            System.out.println("\n=== Заполнение нового заказа ===");
            System.out.print("Введите страну (или end для завершения): ");
            String country = sc.nextLine().trim();

            if ("end".equalsIgnoreCase(country)) {
                break;
            }

            System.out.print("Введите город: ");
            String city = sc.nextLine().trim();

            System.out.print("Введите вес (кг): ");
            String weightInput = sc.nextLine().trim();

            int weight;
            try {
                weight = Integer.parseInt(weightInput);
                if (weight <= 0) {
                    System.out.println("Вес должен быть положительным числом.");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Некорректный вес. Введите целое положительное число.");
                continue;
            }

            Address address = new Address(country, city);

            Integer pricePerKg = costPerAddress.get(address);

            if (pricePerKg == null) {
                System.out.println("Доставки по этому адресу нет");
                continue; // не добавляем в статистику
            }

            long orderCost = (long) pricePerKg * weight;
            totalCost += orderCost;
            uniqueCountries.add(country);

            System.out.printf("Стоимость доставки составит: %d руб.%n", orderCost);
            System.out.printf("Общая стоимость всех доставок: %d руб.%n", totalCost);
            System.out.printf("Количество уникальных стран: %d%n", uniqueCountries.size());
        }

        System.out.println("Программа завершена.");
        sc.close();
    }
}
