
import java.util.ArrayList;
import java.util.Scanner;

public class GestorTareas {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> tareas = new ArrayList<>();

        tareas.add("Estudiar Java");
        tareas.add("Hacer ejercicio");
        tareas.add("Leer un libro");

        int opcion = 0;

        while (opcion != 4) {

            System.out.println("\n--- MENU ---");
            System.out.println("1. Ver tareas");
            System.out.println("2. Añadir tarea");
            System.out.println("3. Eliminar tarea");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:

                    System.out.println("\nLista de tareas:");

                    for (int i = 0; i < tareas.size(); i++) {
                        System.out.println((i + 1) + ". " + tareas.get(i));
                    }

                    break;

                case 2:

                    System.out.print("Nueva tarea: ");
                    String nuevaTarea = scanner.nextLine();

                    tareas.add(nuevaTarea);

                    System.out.println("Tarea añadida.");

                    break;

                case 3:

                    System.out.println("¿Que tarea quieres eliminar?");

                    for (int i = 0; i < tareas.size(); i++) {
                        System.out.println((i + 1) + ". " + tareas.get(i));
                    }

                    int eliminar = scanner.nextInt();

                    if (eliminar > 0 && eliminar <= tareas.size()) {

                        tareas.remove(eliminar - 1);

                        System.out.println("Tarea eliminada.");

                    } else {

                        System.out.println("Numero incorrecto.");
                    }

                    break;

                case 4:

                    System.out.println("Cerrando programa...");
                    break;

                default:

                    System.out.println("Opcion no valida.");
            }
        }

        scanner.close();
    }
}