package backend;

import java.util.*;
import java.util.concurrent.*;

public class TaskManager {
    private List<Task> tareas = new ArrayList<>();

    public void agregar(Task tarea) {
        tareas.add(tarea);
    }

    public Task buscar(String nombre) throws Exception {
        return tareas.stream()
                .filter(t -> t.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElseThrow(() -> new Exception("Tarea no encontrada"));
    }

    public void modificar(String nombre, String nuevaDescripcion) throws Exception {
        Task t = buscar(nombre);
        t.setDescripcion(nuevaDescripcion);
    }

    public void eliminar(String nombre) throws Exception {
        Task t = buscar(nombre);
        tareas.remove(t);
    }

    public List<Task> ordenarPorNombre() {
        List<Task> copia = new ArrayList<>(tareas);
        Collections.sort(copia);
        return copia;
    }

    public List<Task> ordenarPorFecha() {
        List<Task> copia = new ArrayList<>(tareas);
        copia.sort(Comparator.comparing(Task::getFecha));
        return copia;
    }

    public void procesarEnParalelo() {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        for (Task t : tareas) {
            executor.submit(() -> {
                System.out.println("Procesando: " + t);
            });
        }
        executor.shutdown();
    }

    public List<Task> getTareas() {
        return tareas;
    }
}

