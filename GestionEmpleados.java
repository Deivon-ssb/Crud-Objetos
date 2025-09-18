import java.util.Scanner;

public class GestionEmpleados {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Trabajador[] lista = new Trabajador[10];
        int total = 0;

        int opcion;
        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Registrar empleados");
            System.out.println("2. Ver empleados");
            System.out.println("3. Ordenar empleados por nombre (A-Z)");
            System.out.println("4. Modificar información de un empleado");
            System.out.println("5. Eliminar empleado");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    total = registrarEmpleados(lista, total, entrada);
                    break;
                case 2:
                    listarEmpleados(lista, total);
                    break;
                case 3:
                    ordenarPorNombre(lista, total);
                    System.out.println("✅ Empleados ordenados alfabéticamente.");
                    break;
                case 4:
                    modificarEmpleado(lista, total, entrada);
                    break;
                case 5:
                    total = eliminarEmpleado(lista, total, entrada);
                    break;
                case 6:
                    System.out.println("👋 Finalizando el programa...");
                    break;
                default:
                    System.out.println("⚠ Opción incorrecta.");
            }
        } while (opcion != 6);

        entrada.close();
    }

    // 1. Registro de empleados
    public static int registrarEmpleados(Trabajador[] lista, int total, Scanner entrada) {
        while (total < lista.length) {
            System.out.print("Ingrese el nombre del empleado (o -1 para detener): ");
            String nombre = entrada.nextLine();
            if (nombre.equals("-1")) break;

            System.out.print("Ingrese el sueldo del empleado (o -1 para detener): ");
            double sueldo = entrada.nextDouble();
            entrada.nextLine();
            if (sueldo == -1) break;

            lista[total] = new Trabajador(nombre, sueldo);
            total++;
        }
        return total;
    }

    // 2. Mostrar empleados
    public static void listarEmpleados(Trabajador[] lista, int total) {
        if (total == 0) {
            System.out.println("⚠ No hay empleados en la base de datos.");
            return;
        }
        System.out.println("\n=== Empleados Registrados ===");
        for (int i = 0; i < total; i++) {
            System.out.println((i + 1) + ". " + lista[i].getNombre() +
                    " | Sueldo: " + lista[i].getSueldo());
        }
    }

    // 3. Ordenar empleados alfabéticamente (burbuja)
    public static void ordenarPorNombre(Trabajador[] lista, int total) {
        for (int i = 0; i < total - 1; i++) {
            for (int j = 0; j < total - 1 - i; j++) {
                if (lista[j].getNombre().compareToIgnoreCase(lista[j + 1].getNombre()) > 0) {
                    Trabajador aux = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = aux;
                }
            }
        }
    }

    // 4. Modificar datos de un empleado
    public static void modificarEmpleado(Trabajador[] lista, int total, Scanner entrada) {
        listarEmpleados(lista, total);
        if (total == 0) return;

        System.out.print("Seleccione el número del empleado a modificar: ");
        int indice = entrada.nextInt() - 1;
        entrada.nextLine();

        if (indice < 0 || indice >= total) {
            System.out.println("⚠ Número no válido.");
            return;
        }

        System.out.print("Nuevo nombre (actual: " + lista[indice].getNombre() + "): ");
        String nuevoNombre = entrada.nextLine();
        if (!nuevoNombre.isEmpty()) {
            lista[indice].setNombre(nuevoNombre);
        }

        System.out.print("Nuevo sueldo (actual: " + lista[indice].getSueldo() + "): ");
        double nuevoSueldo = entrada.nextDouble();
        entrada.nextLine();
        lista[indice].setSueldo(nuevoSueldo);

        System.out.println("✅ Datos actualizados correctamente.");
    }

    // 5. Eliminar empleado
    public static int eliminarEmpleado(Trabajador[] lista, int total, Scanner entrada) {
        listarEmpleados(lista, total);
        if (total == 0) return total;

        System.out.print("Ingrese el número del empleado a eliminar: ");
        int indice = entrada.nextInt() - 1;
        entrada.nextLine();

        if (indice < 0 || indice >= total) {
            System.out.println("⚠ Número no válido.");
            return total;
        }

        for (int i = indice; i < total - 1; i++) {
            lista[i] = lista[i + 1];
        }
        lista[total - 1] = null;
        total--;

        System.out.println("✅ Empleado eliminado.");
        return total;
    }
}

// === CLASE TRABAJADOR ===
class Trabajador {
    private String nombre;
    private double sueldo;

    public Trabajador(String nombre, double sueldo) {
        this.nombre = nombre;
        this.sueldo = sueldo;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getSueldo() { return sueldo; }
    public void setSueldo(double sueldo) { this.sueldo = sueldo; }
}
