/**
 * Clase abstracta Proceso
 * Representa un proceso genérico del sistema operativo simulado.
 * Cada proceso tiene un PID y un nombre, y puede ejecutarse de forma polimórfica.
 *
 * Ricardo Escobar
 * CC2008 - Programación Orientada a Objetos
 * Universidad del Valle de Guatemala
 */
public abstract class Proceso {
    private int pid;       // Identificador único del proceso
    private String nombre; // Nombre del proceso

    /**
     * Constructor de la clase Proceso
     * @param pid Identificador único
     * @param nombre Nombre del proceso
     */
    public Proceso(int pid, String nombre) {
        this.pid = pid;
        this.nombre = nombre;
    }

    public int getPid() {
        return pid;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Método abstracto que será implementado por las subclases.
     * @return Descripción de la ejecución del proceso.
     */
    public abstract String ejecutar();

    @Override
    public String toString() {
        return "PID: " + pid + ", Nombre: " + nombre;
    }
}
