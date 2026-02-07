package com.ehu.javacafe.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

@Service
public class BeverageHistoryService {
    private static final Logger logger = LoggerFactory.getLogger(BeverageHistoryService.class);

    @Value("${beverage.history.file:beverage_history.log}")
    private String historyFilePath;

    private BufferedWriter writer;

    @PostConstruct
    public void init() {
        logger.info("BeverageHistoryService: Initializing... Opening file: {}", historyFilePath);
        try {
            writer = new BufferedWriter(new FileWriter(historyFilePath, true));
            writer.write("--- Session Started at " + LocalDateTime.now() + " ---\n");
            writer.flush();
        } catch (IOException e) {
            logger.error("Failed to initialize history file writer", e);
        }
    }

    public void logSelection(String selectionDetails) {
        if (writer != null) {
            try {
                writer.write(LocalDateTime.now() + ": " + selectionDetails + "\n");
                writer.flush();
            } catch (IOException e) {
                logger.error("Failed to write to history file", e);
            }
        }
    }

    @PreDestroy
    public void destroy() {
        logger.info("BeverageHistoryService: Destroying... Closing file.");
        if (writer != null) {
            try {
                writer.write("--- Session Ended at " + LocalDateTime.now() + " ---\n");
                writer.close();
            } catch (IOException e) {
                logger.error("Failed to close history file writer", e);
            }
        }
    }
}
