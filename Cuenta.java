import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

/**
 * La clase Cuenta gestiona las operaciones y el estado de una cuenta bancaria.
 */
public class Cuenta {

    // --- Atributos ---
    private String codCuenta;
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0;

    // --- Constructores ---
    public Cuenta(String pNombreCuentaHabiente, double pSaldo) {
        this.nombreCuentaHabiente = pNombreCuentaHabiente;
        this.saldo = pSaldo;
        this.fechaCreacion = establecerFechaCreacion();
        
        cantCuentasCreadas++;
        this.codCuenta = "cta-" + cantCuentasCreadas;
        
        this.cantDepositosRealizados = 0;
        this.cantRetirosExitososRealizados = 0;
    }

    public Cuenta(double pSaldo) {
        this("No especificado", pSaldo);
    }
    
    private String establecerFechaCreacion() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return formatoFecha.format(fecha);
    }

    // --- Métodos Modificadores (Setters) ---
    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        this.nombreCuentaHabiente = pNombreCuentaHabiente;
    }

    // --- Métodos de Acceso (Getters) ---
    public String getCodCuenta() {
        return this.codCuenta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    // --- Método de Clase (static) ---
    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    // --- Métodos de Comportamiento ---
    public double depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            this.cantDepositosRealizados++;
        }
        return this.saldo;
    }

    private boolean validarRetiro(double monto) {
        return this.saldo >= monto;
    }

    public double retirar(double monto) {
        if (monto > 0 && validarRetiro(monto)) {
            this.saldo -= monto;
            this.cantRetirosExitososRealizados++;
        }
        return this.saldo;
    }

    public String toString() {
        String estado = "========================================\n" +
                        "Estado de la Cuenta\n" +
                        "----------------------------------------\n" +
                        "Código: " + this.codCuenta + "\n" +
                        "Titular: " + this.nombreCuentaHabiente + "\n" +
                        "Saldo: ₡" + String.format("%.2f", this.saldo) + "\n" +
                        "Fecha de Creación: " + this.fechaCreacion + "\n" +
                        "----------------------------------------\n" +
                        "Depósitos realizados: " + this.cantDepositosRealizados + "\n" +
                        "Retiros exitosos: " + this.cantRetirosExitososRealizados + "\n" +
                        "========================================";
        return estado;
    }

} // <-- ESTA ES LA LLAVE DE CIERRE FINAL DE LA CLASE. TODO DEBE ESTAR ANTES.