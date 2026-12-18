import java.util.Scanner;

public class MyThirdHomeTask {
    public static int calculateCustoms(int priceRub, int weightKg) {
        int fee = priceRub + weightKg * 1000;
        return fee;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Здравствуйте! Рассчитаем пошлину за провоз товара.");
        System.out.print("Введите цену товара (в руб.):");
        int price = scanner.nextInt();
        System.out.print("Введите вес товара (в руб.):");
        int weight = scanner.nextInt();

        int duty = calculateCustoms(price, weight);
        System.out.println("Размер пошлины: " + duty + " рублей.");

    }
}
