import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorEstudiantes sistema= new GestorEstudiantes();

        Scanner sc= new Scanner(System.in);
        int opcion;

        do {
            System.out.println("-----SISTEMA DE GESTIÓN DE ESTUDIANTES-----");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Mostrar estudiantes");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Eliminar estudiante");
            System.out.println("0. Salir");
            System.out.print("Ingresa una opción: ");
            opcion=sc.nextInt();

            switch (opcion){
                case 1:
                    System.out.println("Ingresa el ID:");
                    sc.nextLine();
                    String id=sc.nextLine();
                    System.out.println("Ingresa nombre:");
                    String nombre=sc.nextLine();
                    System.out.println("Ingresa edad: ");
                    int edad=sc.nextInt();
                    System.out.println("Ingresa el promedio:");
                    double promedio=sc.nextDouble();
                    sistema.agregarEstudiante(new Estudiante(id,nombre,edad,promedio));
                    break;
                case 2:
                    sistema.mostrarEstudiantes();
                    break;
                case 3:
                    sc.nextLine();
                    System.out.println("Ingresa ID para búsqueda");
                    String idBuscado= sc.nextLine();
                    //sistema.buscarEstudiante(idBuscado);
                    Estudiante esencontrado = sistema.buscarEstudiante(idBuscado);
                    if (esencontrado !=null) {
                        System.out.println("Estudiante encontrado");
                        System.out.println(esencontrado);
                    } else {
                        System.out.println("Estudiante no encontrado");
                    }
                    break;
                case 4:
                    sc.nextLine();
                    System.out.println("Ingresa ID del estudiante");
                    String idEliminar= sc.nextLine();
                    sistema.eliminarEstudiante(idEliminar);
                    break;
                case 0:
                    System.out.println("¡¡Saliendo del sistema!!");
                    break;
                default:
                    System.out.println("Por favor, ingresa una opción válida");
            }
        } while(opcion !=0);
        sc.close();

    }
}
