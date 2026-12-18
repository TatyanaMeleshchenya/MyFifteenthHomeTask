package my_fifteenth_home_task.calculator;

public class Main {

    public static void main(String[] args) {

        Calculator calc = Calculator.instance.get();

        int a = calc.plus.apply(1, 2);   // 3
        int b = calc.minus.apply(1, 1);  // 0
        int c;

        if (calc.isPositive.test(b)) {
            c = calc.devide.apply(a, b);
            calc.println.accept(c);
        } else {
            try {
                c = calc.devide.apply(a, b);
                calc.println.accept(c);
            } catch (ArithmeticException e) {
                System.out.println("Ошибка: деление на ноль недопустимо! " + e.getMessage());
            }
        }

        calc.println.accept(calc.multiply.apply(a, 5)); // 15
        calc.println.accept(calc.pow.apply(4));          // 16
        calc.println.accept(calc.abs.apply(-7));         // 7
        System.out.println(calc.isPositive.test(-3));    // false
    }
}
