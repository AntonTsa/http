package org.example.http;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class to download HTTP status images.
 */
public class HttpStatusImageDownloader {
    private static final Logger LOGGER = LoggerFactory.getLogger(HttpStatusImageDownloader.class);
    private final HttpStatusChecker checker = new HttpStatusChecker();

    /**
     * Download the image for the given HTTP status code.
     *
     * @param code - HTTP status code
     */
    public void downloadStatusImage(int code) {
        try {
            String url = checker.getStatusImage(code);
            byte[] data = checker.getImageByUrl(url);
            saveFile(code, data);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            LOGGER.error(e.getMessage());
        }

    }

    private void saveFile(int code, byte[] data) {
        // Implementation to save the file
        Path output = Path.of("images", code + ".jpg");

        try {
            Files.createDirectories(output.getParent());
            // Записуємо байти у файл
            if (!Files.exists(output)) {
                Files.write(output, data);
                LOGGER.info("Saved: {}", output.toAbsolutePath());
            } else {
                LOGGER.info("File already exists: {}", output.toAbsolutePath());
            }
        } catch (IOException e) {
            LOGGER.error(e.getMessage());
        }
    }
}
