package central;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ListaPacientes lista = new ListaPacientes();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== CENTRAL DE PACIENTES ===");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Buscar paciente");
            System.out.println("3. Eliminar paciente");
            System.out.println("4. Mostrar todos los pacientes");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese clínica: ");
                    String clinica = sc.nextLine();

                    Paciente p = new Paciente(id, nombre, edad, clinica);
                    lista.agregarPaciente(p);
                    break;

                case 2:
                    System.out.print("Ingrese ID a buscar: ");
                    int idBuscar = sc.nextInt();
                    Paciente encontrado = lista.buscarPaciente(idBuscar);
                    if (encontrado != null) {
                        System.out.println("✅ Paciente encontrado: " + encontrado);
                    } else {
                        System.out.println("⚠ Paciente no encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese ID a eliminar: ");
                    int idEliminar = sc.nextInt();
                    if (lista.eliminarPaciente(idEliminar)) {
                        System.out.println("✅ Paciente eliminado.");
                    } else {
                        System.out.println("⚠ Paciente no encontrado.");
                    }
                    break;

                case 4:
                    lista.mostrarPacientes();
                    break;

                case 0:
                    System.out.println("👋 Saliendo del sistema...");
                    break;

                default:
                    System.out.println("⚠ Opción no válida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
