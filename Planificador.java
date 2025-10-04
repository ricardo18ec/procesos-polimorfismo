import java.util.ArrayList;

/**
 * Clase Planificador
 * Se encarga de administrar los procesos registrados en el sistema
 * y ejecutarlos polimórficamente.
 */
public class Planificador {
    private ArrayList<Proceso> procesos; // Lista de procesos a ejecutar

    /**
     * Constructor que inicializa la lista vacía de procesos
     */
    public Planificador() {
        procesos = new ArrayList<>();
    }

    /**
     * Agrega un nuevo proceso al planificador
     * @param p Proceso a agregar
     */
    public void agregarProceso(Proceso p) {
        procesos.add(p);
    }

    /**
     * Ejecuta todos los procesos registrados y devuelve sus resultados
     * @return Lista de Strings con los resultados de cada ejecución
     */
    public ArrayList<String> ejecutarProcesos() {
        ArrayList<String> resultados = new ArrayList<>();
        for (Proceso p : procesos) {
            resultados.add(p.ejecutar()); // Uso de polimorfismo
        }
        return resultados;
    }
    public ArrayList<String> listarProcesos() {
    ArrayList<String> lista = new ArrayList<>();
    for (Proceso p : procesos) {
        lista.add(p.toString());
    }
    return lista;
    }

}

