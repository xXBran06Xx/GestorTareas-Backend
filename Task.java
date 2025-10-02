package backend;

import java.time.LocalDate;

public class Task implements Comparable<Task> {
    private String nombre;
    private String descripcion;
    private LocalDate fecha;

    public Task(String nombre, String descripcion, LocalDate fecha) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fecha = fecha;
    }

    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public LocalDate getFecha() { return fecha; }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    @Override
    public String toString() {
        return nombre + " - " + descripcion + " (" + fecha + ")";
    }

    @Override
    public int compareTo(Task otra) {
        return this.nombre.compareTo(otra.nombre);
    }
}
