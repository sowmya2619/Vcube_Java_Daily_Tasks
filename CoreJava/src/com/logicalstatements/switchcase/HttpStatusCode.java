package com.logicalstatements.switchcase;
import java.util.Scanner;

public class HttpStatusCode {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== HTTP STATUS CODE SYSTEM =====");

        System.out.print("Enter HTTP Status Code: ");

        int code = sc.nextInt();

        switch (code) {

            // 1xx - Informational
            case 100:
                System.out.println("Continue");
                break;

            case 101:
                System.out.println("Switching Protocols");
                break;

            case 102:
                System.out.println("Processing");
                break;

            case 103:
                System.out.println("Early Hints");
                break;

            // 2xx - Success
            case 200:
                System.out.println("OK");
                break;

            case 201:
                System.out.println("Created");
                break;

            case 202:
                System.out.println("Accepted");
                break;

            case 203:
                System.out.println("Non-Authoritative Information");
                break;

            case 204:
                System.out.println("No Content");
                break;

            case 205:
                System.out.println("Reset Content");
                break;

            case 206:
                System.out.println("Partial Content");
                break;

            // 3xx - Redirection
            case 300:
                System.out.println("Multiple Choices");
                break;

            case 301:
                System.out.println("Moved Permanently");
                break;

            case 302:
                System.out.println("Found");
                break;

            case 303:
                System.out.println("See Other");
                break;

            case 304:
                System.out.println("Not Modified");
                break;

            case 307:
                System.out.println("Temporary Redirect");
                break;

            case 308:
                System.out.println("Permanent Redirect");
                break;

            // 4xx - Client Errors
            case 400:
                System.out.println("Bad Request");
                break;

            case 401:
                System.out.println("Unauthorized");
                break;

            case 402:
                System.out.println("Payment Required");
                break;

            case 403:
                System.out.println("Forbidden");
                break;

            case 404:
                System.out.println("Not Found");
                break;

            case 405:
                System.out.println("Method Not Allowed");
                break;

            case 406:
                System.out.println("Not Acceptable");
                break;

            case 408:
                System.out.println("Request Timeout");
                break;

            case 409:
                System.out.println("Conflict");
                break;

            case 410:
                System.out.println("Gone");
                break;

            case 415:
                System.out.println("Unsupported Media Type");
                break;

            case 422:
                System.out.println("Unprocessable Content");
                break;

            case 429:
                System.out.println("Too Many Requests");
                break;

            // 5xx - Server Errors
            case 500:
                System.out.println("Internal Server Error");
                break;

            case 501:
                System.out.println("Not Implemented");
                break;

            case 502:
                System.out.println("Bad Gateway");
                break;

            case 503:
                System.out.println("Service Unavailable");
                break;

            case 504:
                System.out.println("Gateway Timeout");
                break;

            case 505:
                System.out.println("HTTP Version Not Supported");
                break;

            default:
                System.out.println("Unknown HTTP Status Code");
        }

        sc.close();
    }
}
