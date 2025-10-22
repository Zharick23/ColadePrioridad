package ColaPrioridadSimple;
import java.util.Scanner;

public class ColaPrioridadSimple {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Arreglos para nombres y prioridades
        String[] nombres = new String[5];
        int[] prioridad = new int[5];

        // Ingresar datos
        System.out.println("=== Ingreso de procesos ===");
        for (int i = 0; i < 5; i++) {
            System.out.print("Nombre del proceso " + (i + 1) + ": ");
            nombres[i] = entrada.next();
            System.out.print("Prioridad (1 = alta, 5 = baja): ");
            prioridad[i] = entrada.nextInt();
            System.out.println();
        }

        // Ordenar los procesos según prioridad (orden burbuja)
        for (int i = 0; i < 5 - 1; i++) {
            for (int j = 0; j < 5 - 1 - i; j++) {
                if (prioridad[j] > prioridad[j + 1]) {
                    // Intercambiar prioridad
                    int temp = prioridad[j];
                    prioridad[j] = prioridad[j + 1];
                    prioridad[j + 1] = temp;

                    // Intercambiar nombres
                    String tempNom = nombres[j];
                    nombres[j] = nombres[j + 1];
                    nombres[j + 1] = tempNom;
                }
            }
        }

        // Mostrar procesos según prioridad
        System.out.println("=== Procesos ordenados por prioridad ===");
        for (int i = 0; i < 5; i++) {
            System.out.println("Proceso: " + nombres[i] + " | Prioridad: " + prioridad[i]);
        }

        // Simular ejecución
        System.out.println("\n=== Ejecución de procesos ===");
        for (int i = 0; i < 5; i++) {
            System.out.println("Ejecutando → " + nombres[i]);
        }

        entrada.close();
    }
}

