package dut.pd3.io;

import dut.pd3.Transaction;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// перетворює один рядок CSV у Transaction
public class CsvLineParser {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Transaction parse(String line) {
        String[] parts = line.split(",", 3);
        if (parts.length < 3) {
            throw new IllegalArgumentException("Неправильний рядок: " + line);
        }
        LocalDate date = LocalDate.parse(parts[0].trim(), FORMAT);
        double amount = Double.parseDouble(parts[1].trim());
        return new Transaction(date, amount, parts[2].trim());
    }
}
