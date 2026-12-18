import java.util.Scanner;

public class MyFourthHomeTask {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите год в формате yyyy");
        int year = scanner.nextInt();
        int days;
        if (year % 400 == 0) {
            days = 366;
            System.out.println("Колличество дней " + days);
        }
        else if(year %100==0) {
            days = 365;
            System.out.println("Колличество дней " + days);
         }
        else if(year %4==0) {
            days = 366;
            System.out.println("Колличество дней " + days);
        }
        else {
            System.out.println("Колличество дней 365");
        }
   }
}
