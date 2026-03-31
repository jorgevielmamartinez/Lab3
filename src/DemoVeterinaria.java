import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class DemoVeterinaria {
    static void main(String[] args) {
        ArrayList<PacienteMascota> p = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        LocalDate fechaCanino = LocalDate.of(2026, 04, 11);
        LocalDate fechaFelino = LocalDate.of(2026, 05, 10);
        LocalDate fechaExotico = LocalDate.of(2026, 06, 05);
        Especie[] especies = Especie.values();
        LocalDate[] fechas = {fechaCanino, fechaFelino, fechaExotico};

        System.out.println(">>>Registrando nuevas Mascotas<<<");
        for (int i = 0; i < especies.length; i++) {
            System.out.println("\nIngrese los datos para la mascota de la categoria " + especies[i] + ":");
            System.out.println("Nombre de la mascota");
            String nombre = sc.nextLine();
            System.out.println("Ingrese el peso ideal");
            int peso = sc.nextInt();
            sc.nextLine(); //limpio el buffer
            System.out.println("Ingrese el nombre del duenio");
            String duenio = sc.nextLine();

            p.add(new PacienteMascota(nombre, especies[i], peso, duenio, fechas[i]));
        }

        boolean salir = false;
        int opcion;
        while (!salir) {
            System.out.println("---MENU DE OPCIONES---");
            System.out.println("1.ListarPacientes");
            System.out.println("2.Dias restantes para vacunas");
            System.out.println("3.Actualizar el nombre de la red");
            System.out.println("4.Salir");
            System.out.println("Ingrese una opcion");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\n---Lista de Pacientes---");
                    ListarPacientes(p);
                    break;
                case 2:
                    System.out.println("---Dias restantes para las vacunas---");
                    for (PacienteMascota pacienteMascota : p) {
                        System.out.println("A la mascota " + pacienteMascota.getNombreMascota() + "le quedan " + pacienteMascota.DiasParaVacuna() + " dias para la vacuna");
                    }
                    break;
                case 3:
                    PacienteMascota.ActualizarNombreRed("Letirinaria");
                    break;
                case 4:
                    salir = true;
                    System.out.println("\nSaliendo del sistema...");
                default:
                    System.out.println("\nIngrese una opcion correcta");
            }
        }
        sc.close();
    }
}

public static void ListarPacientes(ArrayList<PacienteMascota> pacienteMascotas) {
    if (pacienteMascotas.isEmpty()) {
        System.out.println("No hay mascotas registradas");
        return;
    }
    for (PacienteMascota p : pacienteMascotas) {
        System.out.println(p.toString());
    }
}

