
public class GestorTareas {

    public static void main(String[] args) {

        String[] tareas = {
            "Estudiar Java",
            "Hacer ejercicio",
            "Leer un libro"
        };

        System.out.println("Lista de tareas:");

        for (int i = 0; i < tareas.length; i++) {
            System.out.println((i + 1) + ". " + tareas[i]);
        }

        // TODO:
        // - Añadir nuevas tareas
        // - Eliminar tareas
        // - Guardar tareas en archivo
        // - Crear menú interactivo

    }
}