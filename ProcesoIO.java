/**
 * Clase ProcesoIO
 * Representa un proceso que depende de operaciones de entrada/salida
 * como disco, teclado o red.
 */
public class ProcesoIO extends Proceso {

    public ProcesoIO(int pid, String nombre) {
        super(pid, nombre);
    }

    @Override
    public String ejecutar() {
        return "Proceso IO [" + getPid() + "] " + getNombre() + " esperando recurso de entrada/salida.";
    }
}

