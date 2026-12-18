import java.util.Scanner;

public class DlyaSamZanyatii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Здравствуйте,введите число: ");
        int a = sc.nextInt();
        if (a < 0) {
            System.out.println("Ваше число отрицательное");
        } else if (a > 0) {
            System.out.println("Ваше число положительное");
        } else {
            System.out.println("Ваше число равно нулю");
        }
    }
}
