import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase principal para interactuar con el sistema de Cuentas a través de un menú de consola.
 */
public class PrincipalCuenta {

    private static ArrayList<Cuenta> listaCuentas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static Cuenta cuentaActual = null;

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea.

            switch (opcion) {
                case 1:
                    crearCuenta();
                    break;
                case 2:
                    mostrarCantidadCuentasCreadas();
                    break;
                case 3:
                    listarCuentas();
                    break;
                case 4:
                    seleccionarCuenta();
                    break;
                case 5:
                    depositarEnCuentaActual();
                    break;
                case 6:
                    retirarDeCuentaActual();
                    break;
                case 7:
                    consultarSaldoCuentaActual();
                    break;
                case 8:
                    consultarEstadoCuentaActual();
                    break;
                case 0:
                    System.out.println("Gracias por usar el sistema. Adiós.");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtelo de nuevo.");
            }
        } while (opcion != 0);
        
        scanner.close();
    }

    public static void mostrarMenu() {
        System.out.println("\nMenú principal");
        if (cuentaActual != null) {
            System.out.println("--> Cuenta seleccionada: " + cuentaActual.getCodCuenta());
        } else {
            System.out.println("--> Ninguna cuenta seleccionada.");
        }
        System.out.println("-----------------------------------");
        System.out.println("1) Crear Cuenta");
        System.out.println("2) Conocer la cantidad de Cuentas Creadas");
        System.out.println("3) Listar Cuentas");
        System.out.println("4) Seleccionar Cuenta actual");
        System.out.println("5) Depositar");
        System.out.println("6) Retirar");
        System.out.println("7) Consultar Saldo");
        System.out.println("8) Consultar Estado (toString)");
        System.out.println("0) Salir");
        System.out.print("Digite una opción: ");
    }

    public static void crearCuenta() {
        System.out.print("Ingrese el saldo inicial: ");
        double saldo = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("¿Desea ingresar el nombre del titular ahora? (s/n): ");
        String respuesta = scanner.nextLine();

        Cuenta nuevaCuenta;
        if (respuesta.equalsIgnoreCase("s")) {
            System.out.print("Ingrese el nombre del titular: ");
            String nombre = scanner.nextLine();
            nuevaCuenta = new Cuenta(nombre, saldo);
        } else {
            nuevaCuenta = new Cuenta(saldo);
        }
        listaCuentas.add(nuevaCuenta);
        System.out.println("Cuenta creada exitosamente. Código asignado: " + nuevaCuenta.getCodCuenta());
    }

    public static void mostrarCantidadCuentasCreadas() {
        System.out.println("Cantidad total de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
    }

    public static void listarCuentas() {
        System.out.println("\n--- Listado de Cuentas ---");
        if (listaCuentas.isEmpty()) {
            System.out.println("No hay cuentas creadas.");
        } else {
            for (Cuenta cuenta : listaCuentas) {
                System.out.println("Código: " + cuenta.getCodCuenta() + " | Titular: " + cuenta.getCodCuenta() + " | Saldo: " + String.format("%.2f", cuenta.getSaldo()));
            }
        }
    }

    public static void seleccionarCuenta() {
        System.out.print("Ingrese el código de la cuenta a seleccionar (ej: cta-1): ");
        String codigoBuscado = scanner.nextLine();
        
        boolean encontrada = false;
        for (Cuenta cuenta : listaCuentas) {
            if (cuenta.getCodCuenta().equalsIgnoreCase(codigoBuscado)) {
                cuentaActual = cuenta;
                encontrada = true;
                System.out.println("Cuenta " + codigoBuscado + " seleccionada.");
                
                if (cuenta.getCodCuenta().contains("No especificado")) {
                    System.out.print("El titular no ha sido especificado. ¿Desea agregarlo ahora? (s/n): ");
                    if(scanner.nextLine().equalsIgnoreCase("s")){
                        System.out.print("Ingrese el nuevo nombre del titular: ");
                        cuentaActual.setNombreCuentaHabiente(scanner.nextLine());
                        System.out.println("Nombre del titular actualizado.");
                    }
                }
                break;
            }
        }
        
        if (!encontrada) {
            System.out.println("No se encontró ninguna cuenta con ese código.");
        }
    }

    private static void depositarEnCuentaActual() {
        if (cuentaActual == null) {
            System.out.println("Error: Primero debe seleccionar una cuenta (Opción 4).");
            return;
        }
        System.out.print("Ingrese el monto a depositar: ");
        double monto = scanner.nextDouble();
        scanner.nextLine();
        double nuevoSaldo = cuentaActual.depositar(monto);
        System.out.println("Depósito exitoso. Nuevo saldo: " + String.format("%.2f", nuevoSaldo));
    }

    private static void retirarDeCuentaActual() {
        if (cuentaActual == null) {
            System.out.println("Error: Primero debe seleccionar una cuenta (Opción 4).");
            return;
        }
        System.out.print("Ingrese el monto a retirar: ");
        double monto = scanner.nextDouble();
        scanner.nextLine();
        double saldoAnterior = cuentaActual.getSaldo();
        double nuevoSaldo = cuentaActual.retirar(monto);

        if (nuevoSaldo == saldoAnterior && monto > 0) {
            System.out.println("Fondos insuficientes. El retiro no se pudo realizar.");
        } else {
            System.out.println("Retiro exitoso. Nuevo saldo: " + String.format("%.2f", nuevoSaldo));
        }
    }
    
    private static void consultarSaldoCuentaActual() {
         if (cuentaActual == null) {
            System.out.println("Error: Primero debe seleccionar una cuenta (Opción 4).");
            return;
        }
        System.out.println("El saldo actual de la cuenta " + cuentaActual.getCodCuenta() + " es: " + String.format("%.2f", cuentaActual.getSaldo()));
    }
    
    private static void consultarEstadoCuentaActual() {
         if (cuentaActual == null) {
            System.out.println("Error: Primero debe seleccionar una cuenta (Opción 4).");
            return;
        }
        System.out.println(cuentaActual.toString());
    }
}