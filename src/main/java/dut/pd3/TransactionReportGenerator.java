package dut.pd3;

import java.util.List;
import java.util.Map;

public abstract class TransactionReportGenerator {

    public static void printBalanceReport(double totalBalance) {
        System.out.printf("Баланс за всі операції: %.2f грн%n", totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Операцій у " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("Топ-10 витрат:");
        int i = 1;
        for (Transaction t : topExpenses) {
            System.out.printf("%2d) %s  %-22s %10.2f%n", i++, t.getDate(), t.getDescription(), t.getAmount());
        }
    }

    // один символ '*' = 1000 грн, залишок від 500 округлюється вгору
    public static void printChart(String title, Map<String, Double> data) {
        System.out.println(title + " (* = 1000 грн):");
        for (Map.Entry<String, Double> e : data.entrySet()) {
            int stars = (int) Math.round(e.getValue() / 1000);
            System.out.printf("  %-22s | %-16s %8.0f%n", e.getKey(), "*".repeat(stars), e.getValue());
        }
    }
}
