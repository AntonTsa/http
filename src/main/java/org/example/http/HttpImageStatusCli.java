package org.example.http;

import java.util.Scanner;

/**
 * CLI for checking the status of images via HTTP.
 */
public class HttpImageStatusCli {
    private final HttpStatusImageDownloader downloader = new HttpStatusImageDownloader();

    /**
     * Asks for the status of images.
     */
    public void askStatus() {
        System.out.println("Input Http code: ");
        int number = getNumber();
        downloader.downloadStatusImage(number);
    }

    private int getNumber() {
        Scanner scanner = new Scanner(System.in);
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter valid number");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
