package my_ninth_home_task.taxes;

public class UsnIncome extends TaxSystem {
    @Override
    public int calcTaxFor(int debit, int credit) {
        int tax = (debit * 6) / 100;
        return Math.max(0, tax);
    }
}
