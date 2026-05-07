import java.util.ArrayList;
import java.util.Scanner;

class Tarea {

    String nombre;
    boolean completada;

    public Tarea(String nombre) {
        this.nombre = nombre;
        this.completada = false;
    }

    public void mostrarTarea(int numero) {

        String estado;

        if (completada) {
            estado = "[X]";
        } else {
            estado = "[ ]";
        }

        System.out.println(numero + ". " + estado + " " + nombre);
    }
}

public class GestorTareas {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Tarea> tareas = new ArrayList<>();

        tareas.add(new Tarea("Estudiar Java"));
        tareas.add(new Tarea("Ir al gimnasio"));
        tareas.add(new Tarea("Terminar proyecto"));

        int opcion = -1;

        while (opcion != 6) {

            System.out.println("\n===== GESTOR DE TAREAS =====");
            System.out.println("1. Mostrar tareas");
            System.out.println("2. Añadir tarea");
            System.out.println("3. Eliminar tarea");
            System.out.println("4. Completar tarea");
            System.out.println("5. Buscar tarea");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opcion: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:

                    if (tareas.isEmpty()) {

                        System.out.println("No hay tareas.");

                    } else {

                        System.out.println("\n--- LISTA DE TAREAS ---");

                        for (int i = 0; i < tareas.size(); i++) {
                            tareas.get(i).mostrarTarea(i + 1);
                        }
                    }

                    break;

                case 2:

                    System.out.print("Introduce el nombre de la tarea: ");
                    String nombre = scanner.nextLine();

                    tareas.add(new Tarea(nombre));

                    System.out.println("Tarea agregada correctamente.");

                    break;

                case 3:

                    System.out.println("\nSelecciona la tarea a eliminar:");

                    for (int i = 0; i < tareas.size(); i++) {
                        tareas.get(i).mostrarTarea(i + 1);
                    }

                    int eliminar = scanner.nextInt();

                    if (eliminar > 0 && eliminar <= tareas.size()) {

                        tareas.remove(eliminar - 1);

                        System.out.println("Tarea eliminada.");

                    } else {

                        System.out.println("Numero invalido.");
                    }

                    break;

                case 4:

                    System.out.println("\nSelecciona la tarea completada:");

                    for (int i = 0; i < tareas.size(); i++) {
                        tareas.get(i).mostrarTarea(i + 1);
                    }

                    int completar = scanner.nextInt();

                    if (completar > 0 && completar <= tareas.size()) {

                        tareas.get(completar - 1).completada = true;

                        System.out.println("Tarea marcada como completada.");

                    } else {

                        System.out.println("Numero invalido.");
                    }

                    break;

                case 5:

                    System.out.print("Buscar tarea: ");
                    String buscar = scanner.nextLine();

                    boolean encontrada = false;

                    for (int i = 0; i < tareas.size(); i++) {

                        if (tareas.get(i).nombre.toLowerCase().contains(buscar.toLowerCase())) {

                            tareas.get(i).mostrarTarea(i + 1);

                            encontrada = true;
                        }
                    }

                    if (!encontrada) {
                        System.out.println("No se encontraron tareas.");
                    }

                    break;

                case 6:

                    System.out.println("Programa finalizado.");
                    break;

                default:

                    System.out.println("Opcion incorrecta.");
            }
        }

        scanner.close();
    }
}