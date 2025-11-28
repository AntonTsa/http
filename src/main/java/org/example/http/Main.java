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
        HttpStatusImageDownloader downloader = new HttpStatusImageDownloader();
        int[] statusCodes = {200, 201, 204, 301, 400, 401, 403, 404, 500, 502, 503, 1200};

        for (int code : statusCodes) {
            try {
                downloader.downloadStatusImage(code);
            } catch (IllegalArgumentException e) {
                LOGGER.error(e.getMessage());
            }
        }

    }
}
