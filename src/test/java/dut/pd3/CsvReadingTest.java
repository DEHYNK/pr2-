package dut.pd3;

import dut.pd3.io.CsvLineParser;
import dut.pd3.io.ResourceSource;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CsvReadingTest {

    @Test
    void testReadFromResource() throws Exception {
        List<Transaction> list = TransactionCSVReader.readTransactions(new ResourceSource("sample.csv"));
        assertEquals(13, list.size());
        Transaction first = list.get(0);
        assertEquals(LocalDate.of(2024, 2, 3), first.getDate());
        assertEquals(12000.0, first.getAmount());
        assertEquals("Зарплата", first.getDescription());
    }

    @Test
    void testParserRejectsBrokenLine() {
        assertThrows(IllegalArgumentException.class, () -> new CsvLineParser().parse("01-01-2024;100"));
    }

    @Test
    void testTopExpensesAreTenAndSorted() throws Exception {
        List<Transaction> list = TransactionCSVReader.readTransactions(new ResourceSource("sample.csv"));
        List<Transaction> top = TransactionAnalyzer.findTopExpenses(list);
        assertEquals(10, top.size());
        assertEquals(-3100.0, top.get(0).getAmount());
        assertEquals(-2600.0, top.get(1).getAmount());
        for (int i = 1; i < top.size(); i++) {
            assertEquals(true, top.get(i - 1).getAmount() <= top.get(i).getAmount());
        }
    }
}
