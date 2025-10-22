
package ColaPrioridadConLibreria;
import java.util.PriorityQueue;
import java.util.Scanner;

public class ColaPrioridadConLibreria {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Creamos la cola de prioridad
        PriorityQueue<Proceso> cola = new PriorityQueue<>(
            (a, b) -> a.prioridad - b.prioridad
        );

        // Ingreso de procesos
        System.out.println("=== Ingreso de procesos ===");
        for (int i = 0; i < 5; i++) {
            System.out.print("Nombre del proceso " + (i + 1) + ": ");
            String nombre = entrada.next();
            System.out.print("Prioridad (1 = alta, 5 = baja): ");
            int prioridad = entrada.nextInt();

            cola.add(new Proceso(nombre, prioridad));
            System.out.println();
        }

        // Mostrar procesos según prioridad
        System.out.println("=== Procesos en orden de prioridad ===");
        while (!cola.isEmpty()) {
            Proceso p = cola.poll(); // Saca el de mayor prioridad
            System.out.println("Ejecutando → " + p.nombre + " (Prioridad: " + p.prioridad + ")");
        }

        entrada.close();
    }
}
