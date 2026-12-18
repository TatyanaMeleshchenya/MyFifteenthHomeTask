import java.util.Scanner;

public class MyFifthHomeTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int earnings = 0;    // доходы
        int spendings = 0;   // расходы
        int taxRatePercent = 0;


        while (true) {
            // Выводим информацию о возможных операциях пользователю
            System.out.println("\nВыберите операцию и введите её номер:\n1. Добавить новый доход\n2. Добавить новый расход\n3. Выбрать систему налогообложения");
            String input = scanner.nextLine();
            if ("end".equals(input)) {
                break;
            }

            int operation = Integer.parseInt(input);
            switch (operation) {
                case 1:
                    System.out.println("Введите сумму дохода:");
                    String moneyStr = scanner.nextLine(); // Не используйте тут nextInt (!)
                    int money = Integer.parseInt(moneyStr);
                    earnings += money;
                    break;
                case 2:
                    System.out.println("Введите сумму расхода:");
                    String moneyRsh = scanner.nextLine();
                    int money2 = Integer.parseInt(moneyRsh);
                    spendings += money2;
                    break;
                case 3:
                    // Считаем оба варианта налога
                    int taxMinusSpendings = taxEarningsMinusSpendings(earnings, spendings);
                    int taxOnlyEarnings = taxEarnings(earnings);

                    // Советуем более выгодную систему
                    if (taxMinusSpendings <= taxOnlyEarnings) {
                        System.out.println("Мы советуем вам УСН доходы минус расходы");
                        taxRatePercent = 15;
                    } else {
                        System.out.println("Мы советуем вам УСН доходы");
                        taxRatePercent = 6;
                    }

                    System.out.println("Ваш налог составит: "
                            + (taxRatePercent == 15 ? taxMinusSpendings : taxOnlyEarnings) + " рублей");
                    System.out.println("Налог на другой системе: "
                            + (taxRatePercent == 15 ? taxOnlyEarnings : taxMinusSpendings) + " рублей");
                    System.out.println("Экономия: "
                            + Math.abs(taxMinusSpendings - taxOnlyEarnings) + " рублей");
                    break;
                default:
                    System.out.println("Такой операции нет");
            }
        }
        System.out.println("Программа завершена!");
    }

    public static int taxEarningsMinusSpendings(int earnings, int spendings) {// УСН доход минус расход
        int tax = (earnings - spendings) * 15 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }

    public static int taxEarnings(int earnings) {// УСН доход
        int tax = earnings * 6 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }

}
