package my_ninth_home_task.taxes;

public class UsnIncomeMinusExpenses extends TaxSystem {
    @Override
    public int calcTaxFor(int debit, int credit) {
        int base = debit - credit;
        if (base <= 0) {
            return 0;
        }
        int tax = (base * 15) / 100;
        return tax;
    }
}
