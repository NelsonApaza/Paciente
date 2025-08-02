/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registroclinica;

/**
 *
 * @author nelson
 */
public class RegistroClinica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Scanner;

// Clase que representa un Paciente
class Paciente implements Comparable<Paciente> {
    private String nombre;
    private int urgencia; // 1 = más urgente, 5 = menos urgente

    public Paciente(String nombre, int urgencia) {
        this.nombre = nombre;
        this.urgencia = urgencia;
    }

    public String getNombre() {
        return nombre;
    }

    public int getUrgencia() {
        return urgencia;
    }

    // Definir prioridad: menor urgencia = más prioridad
    @Override
    public int compareTo(Paciente otro) {
        return Integer.compare(this.urgencia, otro.urgencia);
    }

    @Override
    public String toString() {
        return "Paciente: " + nombre + " | Urgencia: " + urgencia;
    }
}

public class RegistroTurnosClinica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PriorityQueue<Paciente> cola = new PriorityQueue<>();
        HashSet<String> nombresRegistrados = new HashSet<>(); // Para evitar duplicados

        int opcion;
        do {
            System.out.println("\n=== MENÚ DE TURNOS CLÍNICA ===");
            System.out.println("1. Agregar paciente");
            System.out.println("2. Ver próximo paciente");
            System.out.println("3. Atender paciente");
            System.out.println("4. Ver lista de pacientes pendientes");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre del paciente: ");
                    String nombre = scanner.nextLine();

                    // Validar duplicados
                    if (nombresRegistrados.contains(nombre.toLowerCase())) {
                        System.out.println("❌ El paciente ya está registrado.");
                        break;
                    }

                    System.out.print("Ingrese urgencia (1=alta, 5=baja): ");
                    int urgencia;
                    try {
                        urgencia = Integer.parseInt(scanner.nextLine());
                        if (urgencia < 1 || urgencia > 5) {
                            System.out.println("❌ La urgencia debe estar entre 1 y 5.");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Ingrese un número válido.");
                        break;
                    }

                    Paciente paciente = new Paciente(nombre, urgencia);
                    cola.add(paciente);
                    nombresRegistrados.add(nombre.toLowerCase());
                    System.out.println("✅ Paciente agregado con éxito.");
                    break;

                case 2:
                    if (cola.isEmpty()) {
                        System.out.println("No hay pacientes en espera.");
                    } else {
                        System.out.println("Próximo paciente a atender: " + cola.peek());
                    }
                    break;

                case 3:
                    if (cola.isEmpty()) {
                        System.out.println("No hay pacientes en espera.");
                    } else {
                        Paciente atendido = cola.poll();
                        nombresRegistrados.remove(atendido.getNombre().toLowerCase());
                        System.out.println("✅ Atendiendo a: " + atendido);
                    }
                    break;

                case 4:
                    if (cola.isEmpty()) {
                        System.out.println("No hay pacientes registrados.");
                    } else {
                        System.out.println("\n=== LISTA DE PACIENTES ===");
                        for (Paciente p : cola) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("❌ Opción no válida.");
            }
        } while (opcion != 5);

        scanner.close();
    }
}
// TODO code application logic here
    }
    
