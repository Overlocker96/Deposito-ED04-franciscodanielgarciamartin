package cuentas;

public class Main {
    public static void main(String[] args) throws Exception {
        CCuenta cuenta1;

        cuenta1 = new CCuenta("Antonio López","1000-2365-85-1230456789",2500,0);
        operativa_cuenta(0f, cuenta1);
    }

    public static void operativa_cuenta(float cantidad, CCuenta cuenta1) throws Exception {
        double saldoActual;
        saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es" + saldoActual);
        cuenta1.ingresar(500);
        System.out.println("Ingreso en cuenta: 500.");
        System.out.println("El saldo actual es"+cuenta1.estado());
        cuenta1.retirar(600);
        System.out.println("Retiro en cuenta: 600.");
        System.out.println("El saldo actual es" + cuenta1.estado());
        cuenta1.retirar(2000);
        System.out.println("Retiro en cuenta: 2000.");
        System.out.println("El saldo actual es"+cuenta1.estado());
    }
}