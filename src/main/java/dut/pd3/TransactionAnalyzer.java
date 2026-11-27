package dut.pd3;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

public abstract class TransactionAnalyzer {
    private static final DateTimeFormatter MONTH = DateTimeFormatter.ofPattern("MM-yyyy");

    public static double calculateTotalBalance(List<Transaction> transactions) {
        return transactions.stream().mapToDouble(Transaction::getAmount).sum();
    }

    // monthYear у форматі MM-yyyy, наприклад 01-2024
    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        return (int) transactions.stream()
                .filter(t -> t.getDate().format(MONTH).equals(monthYear))
                .count();
    }

    public static List<Transaction> findTopExpenses(List<Transaction> transactions) {
        return transactions.stream()
                .filter(Transaction::isExpense)
                .sorted(Comparator.comparingDouble(Transaction::getAmount))
                .limit(10)
                .toList();
    }

    public static Optional<Transaction> findBiggestExpense(List<Transaction> transactions, LocalDate from, LocalDate to) {
        return expensesInPeriod(transactions, from, to).min(Comparator.comparingDouble(Transaction::getAmount));
    }

    public static Optional<Transaction> findSmallestExpense(List<Transaction> transactions, LocalDate from, LocalDate to) {
        return expensesInPeriod(transactions, from, to).max(Comparator.comparingDouble(Transaction::getAmount));
    }

    private static java.util.stream.Stream<Transaction> expensesInPeriod(List<Transaction> transactions,
                                                                         LocalDate from, LocalDate to) {
        return transactions.stream()
                .filter(Transaction::isExpense)
                .filter(t -> !t.getDate().isBefore(from) && !t.getDate().isAfter(to));
    }

    // сума витрат (додатне число) по кожному опису
    public static Map<String, Double> expensesByCategory(List<Transaction> transactions) {
        return transactions.stream()
                .filter(Transaction::isExpense)
                .collect(Collectors.groupingBy(Transaction::getDescription, TreeMap::new,
                        Collectors.summingDouble(t -> -t.getAmount())));
    }

    public static Map<String, Double> expensesByMonth(List<Transaction> transactions) {
        return transactions.stream()
                .filter(Transaction::isExpense)
                .collect(Collectors.groupingBy(t -> t.getDate().format(DateTimeFormatter.ofPattern("yyyy-MM")),
                        TreeMap::new, Collectors.summingDouble(t -> -t.getAmount())));
    }
}
