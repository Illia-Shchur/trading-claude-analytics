package com.tradinganalytics.cli;

import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.context.ConfigurableApplicationContext;
import picocli.CommandLine;
import picocli.spring.PicocliSpringFactory;

public final class TradingAnalyticsApplication {
    private TradingAnalyticsApplication() {
    }

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(TradingAnalyticsConfiguration.class);
        application.setBannerMode(Banner.Mode.OFF);
        application.setWebApplicationType(WebApplicationType.NONE);
        application.setLogStartupInfo(false);

        int exitCode;
        try (ConfigurableApplicationContext context = application.run()) {
            var factory = new PicocliSpringFactory(context);
            var command = context.getBean(AnalyticsCommand.class);
            // picocli's lazily created PrintWriters only auto-flush on println, and
            // each subcommand may create its own; a command that ends with print()
            // would lose its buffered output at exit. Install one shared pair on
            // the root (setOut/setErr propagate to every subcommand) and flush it.
            PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out, StandardCharsets.UTF_8), true);
            PrintWriter err = new PrintWriter(new OutputStreamWriter(System.err, StandardCharsets.UTF_8), true);
            CommandLine commandLine = new CommandLine(command, factory).setOut(out).setErr(err);
            try {
                exitCode = commandLine.execute(args);
            } finally {
                out.flush();
                err.flush();
            }
        }
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }
}
