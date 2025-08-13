import java.util.ArrayList;
import java.util.Scanner;

class Main {

    public static CuentaBancaria seleccionarCuenta(ArrayList<CuentaBancaria> cuentas, Scanner sc) {
        for (int i = 0; i < cuentas.size(); i++) {
            System.out.println((i + 1) + ". " + cuentas.get(i).numeroCuenta);
        }
        System.out.println("Seleccione una cuenta bancaria: ");
        int seleccion = sc.nextInt();
        return cuentas.get(seleccion - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CuentaBancaria cuenta1 = new CuentaBancaria("123456789", "Juan Perez", 1500.75);
        CuentaBancaria cuenta2 = new CuentaBancaria("987654321", "Maria Lopez", 2500.00);
        CuentaBancaria cuenta3 = new CuentaBancaria("456789123", "Carlos Sanchez", 300.50);
        CuentaBancaria cuenta4 = new CuentaBancaria("321654987", "Ana Gomez", 1200.00);
        CuentaBancaria cuenta5 = new CuentaBancaria("654987321", "Luis Martinez", 5000.00);

        ArrayList<CuentaBancaria> cuentas = new ArrayList<>();
        cuentas.add(cuenta1);
        cuentas.add(cuenta2);
        cuentas.add(cuenta3);
        cuentas.add(cuenta4);
        cuentas.add(cuenta5);

        CuentaBancaria seleccionada = seleccionarCuenta(cuentas, sc);
        System.out.println("Cuenta seleccionada: " + seleccionada.titular);

        System.out.print("Ingrese monto a depositar: ");
        double dep = sc.nextDouble();
        seleccionada.depositar(dep);

        System.out.print("Ingrese monto a retirar: ");
        double ret = sc.nextDouble();
        seleccionada.retirar(ret);

        System.out.println("Seleccione cuenta destino para transferir:");
        CuentaBancaria destino = seleccionarCuenta(cuentas, sc);

        System.out.print("Monto a transferir: ");
        double trans = sc.nextDouble();
        seleccionada.transferir(destino, trans);

        System.out.println("Saldo final cuenta origen:");
        seleccionada.mostrarDatos();
        System.out.println("Saldo final cuenta destino:");
        destino.mostrarDatos();

        sc.close();
    }
}

final class CuentaBancaria {
    String numeroCuenta;
    String titular;
    double saldo;

    CuentaBancaria(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void mostrarDatos() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito realizado. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Monto inválido.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro realizado. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Monto inválido o saldo insuficiente.");
        }
    }

    public void transferir(CuentaBancaria destino, double monto) {
        if (destino != null && monto > 0 && monto <= saldo) {
            saldo -= monto;
            destino.saldo += monto;
            System.out.println("Se transfirieron $" + monto + " a " + destino.titular);
        } else {
            System.out.println("No se pudo realizar la transferencia.");
        }
    }
}
