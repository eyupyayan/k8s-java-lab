package lab;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {

    public static void main(String[] args) throws Exception {
        int port = Integer.parseInt(AppConfig.getEnv("PORT", "8080"));
        String message = AppConfig.getEnv("APP_MESSAGE", "Hei fra Kubernetes!");
        String apiKey = AppConfig.getEnv("API_KEY", "missing");

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", exchange -> {
            String body = "OK\n"
                    + "message=" + message + "\n"
                    + "apiKeyPresent=" + (!"missing".equals(apiKey)) + "\n";
            respond(exchange, 200, body);
        });

        server.createContext("/health", exchange -> respond(exchange, 200, "healthy\n"));

        server.start();
        System.out.println("Listening on " + port);
    }

    private static void respond(HttpExchange exchange, int code, String body) throws IOException {
        exchange.sendResponseHeaders(code, body.getBytes().length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(body.getBytes());
        }
    }
}
