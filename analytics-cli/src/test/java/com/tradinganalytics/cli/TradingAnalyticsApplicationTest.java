package com.tradinganalytics.cli;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class TradingAnalyticsApplicationTest {
    @TempDir
    Path directory;

    /** {@code position} ends with print(), not println(), so without a flush its whole output was lost at exit. */
    @Test
    void mainFlushesOutputThatDoesNotEndWithPrintln() throws Exception {
        Path snapshot = directory.resolve("position-snapshot.json");
        Files.writeString(snapshot, """
                {"schema":"position-snapshot/1","generated_at":"2026-08-15T09:30:02Z",
                 "source":{"holdings_as_of":"2026-08-15T09:30:02Z"},"portfolio":{"note":"золото — ok"},
                 "dry_powder":{},"positions":[],"futures":{},"trades":{},"deals":{},"performance":{},"coverage":{}}
                """);
        PrintStream original = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));
            TradingAnalyticsApplication.main(new String[] {"position", "all", "--file", snapshot.toString()});
        } finally {
            System.setOut(original);
        }

        JsonNode output = new ObjectMapper().readTree(captured.toString(StandardCharsets.UTF_8));
        assertThat(output.path("ok").asBoolean()).isTrue();
        assertThat(output.path("portfolio").path("note").asText()).isEqualTo("золото — ok");
    }
}
