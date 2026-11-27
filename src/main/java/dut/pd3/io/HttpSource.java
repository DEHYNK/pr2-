package dut.pd3.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class HttpSource implements TransactionSource {
    private final String url;

    public HttpSource(String url) {
        this.url = url;
    }

    @Override
    public List<String> readLines() throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(URI.create(url).toURL().openStream(), StandardCharsets.UTF_8))) {
            return reader.lines().toList();
        }
    }
}
