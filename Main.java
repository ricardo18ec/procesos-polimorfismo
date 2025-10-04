import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase Principal (Main)
 * Simula la administración y ejecución de procesos del sistema operativo.
 * Permite al usuario agregar procesos manualmente y ejecutar todos los registrados.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Planificador planificador = new Planificador();
        int opcion = 0;
        int pid = 1; // contador simple de PID

        do {
            System.out.println("\n===== SISTEMA DE PROCESOS =====");
            System.out.println("1. Agregar Proceso CPU");
            System.out.println("2. Agregar Proceso IO");
            System.out.println("3. Agregar Daemon");
            System.out.println("4. Ver lista de procesos");
            System.out.println("5. Ejecutar todos los procesos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre del proceso CPU: ");
                    String nombreCPU = sc.nextLine();
                    planificador.agregarProceso(new ProcesoCPU(pid++, nombreCPU));
                    System.out.println("✅ Proceso CPU agregado.");
                    break;

                case 2:
                    System.out.print("Ingrese nombre del proceso IO: ");
                    String nombreIO = sc.nextLine();
                    planificador.agregarProceso(new ProcesoIO(pid++, nombreIO));
                    System.out.println("✅ Proceso IO agregado.");
                    break;

                case 3:
                    System.out.print("Ingrese nombre del Daemon: ");
                    String nombreDaemon = sc.nextLine();
                    planificador.agregarProceso(new Daemon(pid++, nombreDaemon));
                    System.out.println("✅ Daemon agregado.");
                    break;

                case 4:
                    System.out.println("\n--- Lista de Procesos ---");
                    for (String p : planificador.listarProcesos()) {
                        System.out.println(p);
                    }
                    break;

                case 5:
                    System.out.println("\n--- Ejecución de Procesos ---");
                    ArrayList<String> resultados = planificador.ejecutarProcesos();
                    for (String r : resultados) {
                        System.out.println(r);
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("⚠️ Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 0);

        sc.close();
    }
}


