package dut.pd3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TransactionAnalyzerTest {
    private List<Transaction> data;

    private static Transaction tx(String date, double amount, String desc) {
        return new Transaction(LocalDate.parse(date), amount, desc);
    }

    @BeforeEach
    void prepare() {
        data = List.of(
                tx("2024-01-10", 8000, "Стипендія"),
                tx("2024-01-12", -300, "Кафе"),
                tx("2024-01-28", -1200, "Продукти"),
                tx("2024-02-02", -450, "Кафе"),
                tx("2024-02-15", 2500, "Підробіток"));
    }

    @Test
    void testCalculateTotalBalance() {
        assertEquals(8550.0, TransactionAnalyzer.calculateTotalBalance(data), 0.001);
    }

    @Test
    void testCalculateTotalBalanceEmpty() {
        assertEquals(0.0, TransactionAnalyzer.calculateTotalBalance(List.of()));
    }

    @Test
    void testCountTransactionsByMonth() {
        assertEquals(3, TransactionAnalyzer.countTransactionsByMonth(data, "01-2024"));
        assertEquals(2, TransactionAnalyzer.countTransactionsByMonth(data, "02-2024"));
        assertEquals(0, TransactionAnalyzer.countTransactionsByMonth(data, "03-2024"));
    }

    @Test
    void testExpensesByCategorySumsSameDescriptions() {
        Map<String, Double> byCat = TransactionAnalyzer.expensesByCategory(data);
        assertEquals(750.0, byCat.get("Кафе"), 0.001);
        assertEquals(1200.0, byCat.get("Продукти"), 0.001);
        assertTrue(!byCat.containsKey("Стипендія"));
    }

    @Test
    void testBiggestAndSmallestInPeriod() {
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);
        assertEquals(-1200, TransactionAnalyzer.findBiggestExpense(data, from, to).orElseThrow().getAmount());
        assertEquals(-300, TransactionAnalyzer.findSmallestExpense(data, from, to).orElseThrow().getAmount());
    }
}
