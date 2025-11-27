package org.example.http;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class to check HTTP status images availability.
 */
public class HttpStatusChecker {
    private static final Logger LOGGER = LoggerFactory.getLogger(HttpStatusChecker.class);

    /**
     * Get the URL of the image for the given HTTP status code.
     *
     * @param code - HTTP status code
     * @return URL of the image
     * @throws IllegalArgumentException - if there is no image for the given status code
     */
    public String getStatusImage(int code) throws IllegalArgumentException {
        String url = "https://http.cat/" + code + ".jpg";
        int statusCode = 0;

        try {
            URI uri = new URI(url);

            HttpRequest request = HttpRequest.newBuilder()
                    .GET()
                    .uri(uri)
                    .build();

            HttpClient client = HttpClient.newBuilder().build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            statusCode = response.statusCode();

            client.close();
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
        }

        if (statusCode == 404) {
            throw new IllegalArgumentException("There is not image for HTTP status " + code);
        }

        return url;
    }
}
