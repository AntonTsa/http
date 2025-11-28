package org.example.http;

import static java.nio.charset.StandardCharsets.UTF_8;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Class to check HTTP status images availability.
 */
public class HttpStatusChecker {
    private static final Logger LOGGER = LoggerFactory.getLogger(HttpStatusChecker.class);
    private final Map<String, byte[]> memo = new HashMap<>();

    /**
     * Get the URL of the image for the given HTTP status code.
     *
     * @param code - HTTP status code
     * @return URL of the image
     * @throws IllegalArgumentException - if there is no image for the given status code
     */
    public String getStatusImage(int code) throws IllegalArgumentException {
        int statusCode = 0;
        String url = "https://http.cat/" + code + ".jpg";

        try {
            URI uri = new URI(url);
            HttpRequest request = HttpRequest.newBuilder()
                    .GET()
                    .uri(uri)
                    .build();

            HttpClient client = HttpClient.newBuilder().build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            memo.put(url, response.body().getBytes(UTF_8));

            statusCode = response.statusCode();

            client.close();
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
        }

        if (statusCode == 404) {
            throw new IllegalArgumentException("No image for status code: " + code);
        }
        return "https://http.cat/" + code + ".jpg";
    }

    /**
     * Get Image bytes by HTTP status code.
     *
     * @param url - http url of image
     * @return array of bytes of image
     */
    public byte[] getImageByUrl(String url) {
        return memo.get(url);
    }
}
