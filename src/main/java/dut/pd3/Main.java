package dut.pd3;

import java.time.LocalDate;
import java.util.List;

public class Main {
    private static final String URL = "https://informer.com.ua/dut/java/pr2.csv";

    public static void main(String[] args) throws Exception {
        List<Transaction> list = TransactionCSVReader.readTransactions(URL);
        System.out.println("Завантажено записів: " + list.size());
        System.out.println();

        TransactionReportGenerator.printBalanceReport(TransactionAnalyzer.calculateTotalBalance(list));
        for (String month : new String[]{"12-2023", "01-2024"}) {
            TransactionReportGenerator.printTransactionsCountByMonth(month,
                    TransactionAnalyzer.countTransactionsByMonth(list, month));
        }
        System.out.println();
        TransactionReportGenerator.printTopExpensesReport(TransactionAnalyzer.findTopExpenses(list));

        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);
        System.out.println();
        System.out.println("Період " + from + " - " + to + ":");
        TransactionAnalyzer.findBiggestExpense(list, from, to)
                .ifPresent(t -> System.out.println("  найбільша витрата: " + t.getDescription() + " " + t.getAmount()));
        TransactionAnalyzer.findSmallestExpense(list, from, to)
                .ifPresent(t -> System.out.println("  найменша витрата: " + t.getDescription() + " " + t.getAmount()));

        System.out.println();
        TransactionReportGenerator.printChart("Витрати по категоріях", TransactionAnalyzer.expensesByCategory(list));
        System.out.println();
        TransactionReportGenerator.printChart("Витрати по місяцях", TransactionAnalyzer.expensesByMonth(list));
    }
}
