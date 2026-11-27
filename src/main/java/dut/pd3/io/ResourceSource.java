package dut.pd3.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

// читає CSV з ресурсів проєкту, зручно для тестів без інтернету
public class ResourceSource implements TransactionSource {
    private final String name;

    public ResourceSource(String name) {
        this.name = name;
    }

    @Override
    public List<String> readLines() throws IOException {
        InputStream in = getClass().getClassLoader().getResourceAsStream(name);
        if (in == null) {
            throw new IOException("Ресурс не знайдено: " + name);
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            return reader.lines().toList();
        }
    }
}
