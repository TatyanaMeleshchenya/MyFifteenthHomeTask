import java.util.Scanner;

public class MySeventhHomeTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] products = {"Хлеб", "Яблоки", "Молоко"};
        int[] prices = {100, 200, 300};
        int[] cart = new int[products.length];

        while (true) {
            System.out.println("Выберете товар и колличество или введите end");
            String input = sc.nextLine();
            if (input.equals("end")) {
                break;
            }
            String[] inputArray = input.split(" ");
            int productNumber = Integer.parseInt(inputArray[0]);
            int productCount = Integer.parseInt(inputArray[1]);
            cart[productNumber - 1] += productCount;

            int sumProducts = 0;
            for (int i = 0; i < products.length; i++) {
                if (cart[i] > 0) {
                    System.out.println("В корзине " + cart[i] + " шт. " + products[i] +
                            " по цене " + prices[i] + " руб./шт.");
                    sumProducts += cart[i] * prices[i];
                }
            }
            System.out.println("Сумма товаров в корзине: " + sumProducts + " руб.");
        }
    }
}
