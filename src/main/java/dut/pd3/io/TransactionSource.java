package dut.pd3.io;

import java.io.IOException;
import java.util.List;

// звідки беруться сирі рядки CSV: з інтернету, з файлу і т.д.
public interface TransactionSource {
    List<String> readLines() throws IOException;
}
