package dut.pd3;

import dut.pd3.io.CsvLineParser;
import dut.pd3.io.HttpSource;
import dut.pd3.io.TransactionSource;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {

    public static List<Transaction> readTransactions(String url) throws IOException {
        return readTransactions(new HttpSource(url));
    }

    public static List<Transaction> readTransactions(TransactionSource source) throws IOException {
        CsvLineParser parser = new CsvLineParser();
        List<Transaction> result = new ArrayList<>();
        for (String line : source.readLines()) {
            if (!line.isBlank()) {
                result.add(parser.parse(line));
            }
        }
        return result;
    }
}
