package my_ninth_home_task;

import my_ninth_home_task.taxes.UsnIncome;
import my_ninth_home_task.taxes.UsnIncomeMinusExpenses;

public class Main {
    public static void main(String[] args) {
        // Создаём компанию с УСН «Доходы»
        Company company1 = new Company("ООО Кошка", new UsnIncome());
        company1.shiftMoney(10000);
        company1.shiftMoney(-3000);
        company1.payTaxes();

        // Создаём компанию с УСН «Доходы минус расходы»
        Company company2 = new Company("ООО Собака", new UsnIncomeMinusExpenses());
        company2.shiftMoney(20000);
        company2.shiftMoney(-15000);
        company2.payTaxes();

        // Меняем систему налогообложения у компании
        company2.setTaxSystem(new UsnIncome());
        company2.shiftMoney(5000);
        company2.payTaxes();
    }
}
