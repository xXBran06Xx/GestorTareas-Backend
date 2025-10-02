package backend;

import java.util.HashMap;
import java.util.Map;

public class MainBackend {
    public static void main(String[] args) {
        LoginService login = new LoginService();
        TaskManager manager = new TaskManager();
        ApiGateway gateway = new ApiGateway(login, manager);

        // Registrar rutas del backend
        gateway.register("/task/add", (data, user, headers) -> {
            try {
                manager.addTask(user, data);
                return "✅ Tarea agregada: " + data;
            } catch (Exception e) {
                return "❌ Error al agregar tarea: " + e.getMessage();
            }
        });

        gateway.register("/task/list", (data, user, headers) -> {
            return "📋 Tareas de " + user + ": " + manager.listTasks(user);
        });

        gateway.register("/task/complete", (data, user, headers) -> {
            try {
                int index = Integer.parseInt(data);
                manager.completeTask(user, index);
                return "✅ Tarea completada en índice: " + index;
            } catch (Exception e) {
                return "❌ Error al completar tarea: " + e.getMessage();
            }
        });

        // Simulación de llamadas al backend
        Map<String, String> H = new HashMap<>();

        System.out.println(gateway.request("admin", "1234", "/task/add", "Preparar presentación", H));
        System.out.println(gateway.request("admin", "1234", "/task/add", "Enviar informe", H));
        System.out.println(gateway.request("admin", "1234", "/task/list", "", H));
        System.out.println(gateway.request("admin", "1234", "/task/complete", "0", H));
        System.out.println(gateway.request("admin", "1234", "/task/list", "", H));

        // Intento de acceso inválido
        System.out.println(gateway.request("user", "wrong", "/task/add", "Tarea inválida", H));
    }
}
