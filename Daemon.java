/**
 * Clase Daemon
 * Representa un proceso en segundo plano (servicio del sistema).
 * Los daemons trabajan de manera continua sin interacción directa del usuario.
 */
public class Daemon extends Proceso {

    public Daemon(int pid, String nombre) {
        super(pid, nombre);
    }

    @Override
    public String ejecutar() {
        return "Daemon [" + getPid() + "] " + getNombre() + " ejecutándose en segundo plano.";
    }
}

