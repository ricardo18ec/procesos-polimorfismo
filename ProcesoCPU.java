/**
 * Clase ProcesoCPU
 * Representa un proceso que consume principalmente recursos de CPU,
 * simulando cálculos intensivos.
 */
public class ProcesoCPU extends Proceso {

    public ProcesoCPU(int pid, String nombre) {
        super(pid, nombre);
    }

    @Override
    public String ejecutar() {
        return "Proceso CPU [" + getPid() + "] " + getNombre() + " ejecutando cálculos intensivos.";
    }
}

