package backend;

import com.sun.net.httpserver.*;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class ApiServer {
    private TaskManager manager;

    public ApiServer(TaskManager manager) {
        this.manager = manager;
    }

    public void iniciar() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/tasks", exchange -> {
            StringBuilder sb = new StringBuilder();
            for (Task t : manager.getTareas()) {
                sb.append(t.toString()).append("\n");
            }
            byte[] response = sb.toString().getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response);
            }
        });
        server.setExecutor(null);
        server.start();
        System.out.println("API iniciada en http://localhost:8080/tasks");
    }
}
