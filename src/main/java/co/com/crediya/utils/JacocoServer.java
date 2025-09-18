package co.com.crediya.utils;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;

public class JacocoServer {
    public static void main(String[] args) throws IOException {
        int port = 8085;
        String reportDir = "build/reports/jacoco/test/html";

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", exchange -> {
            String uriPath = exchange.getRequestURI().getPath();
            Path filePath = Path.of(reportDir, uriPath).normalize();

            if (Files.isDirectory(filePath)) {
                filePath = filePath.resolve("index.html");
            }

            if (Files.exists(filePath)) {
                byte[] bytes = Files.readAllBytes(filePath);
                exchange.getResponseHeaders().add("Content-Type", getMime(filePath.toString()));
                exchange.sendResponseHeaders(200, bytes.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(bytes);
                }
            } else {
                exchange.sendResponseHeaders(404, -1);
            }
        });

        server.start();
        System.out.println("✅ Servidor JaCoCo disponible en http://localhost:" + port);
    }

    private static String getMime(String filename) {
        if (filename.endsWith(".html")) return "text/html";
        if (filename.endsWith(".css")) return "text/css";
        if (filename.endsWith(".js")) return "application/javascript";
        if (filename.endsWith(".png")) return "image/png";
        return "application/octet-stream";
    }
}
