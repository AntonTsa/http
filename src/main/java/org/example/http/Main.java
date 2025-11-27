package org.example.http;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main class.
 */
public class Main {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    /**
     * Main method.
     *
     * @param args - args
     */
    public static void main(String[] args) {
        HttpStatusChecker checker = new HttpStatusChecker();
        try {
            String link = checker.getStatusImage(204);
            System.out.println("Link of 204: " + link);

            link = checker.getStatusImage(1000);
            System.out.println("Link of 1000: " + link);
        } catch (IllegalArgumentException e) {
            LOGGER.error(e.getMessage());
        }
    }
}
