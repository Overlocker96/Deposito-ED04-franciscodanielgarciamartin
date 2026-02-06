package cuentas;

/**
 * Clase CCuenta: gestiona cuenta bancaria (saldo, ingresos, retiradas).
 * @author Francisco Daniel Garcia Martin
 * @version 1.0
 */

public class CCuenta {

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the cuenta
     */
    public String getCuenta() {
        return cuenta;
    }

    /**
     * @param cuenta the cuenta to set
     */
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    /**
     * @return the saldo
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * @param saldo the saldo to set
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * @return the tipoInteres
     */
    public double getTipoInteres() {
        return tipoInteres;
    }

    /**
     * @param tipoInteres the tipoInteres to set
     */
    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }
    private String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInteres;
    
    /**
    * Constructor por defecto sin parámetros.
    */
    public CCuenta() { }
    
    /**
    * Constructor con datos iniciales de cuenta.
    * @param nom nombre titular
    * @param cue número de cuenta
    * @param sal saldo inicial
    * @param tipo tipo de interés
    */
    public CCuenta(String nom, String cue, double sal, double tipo) {
        nombre = nom;
        cuenta = cue;
        saldo = sal;
        tipoInteres = tipo;
    }

    /**
    * Retorna el saldo actual de la cuenta.
    * @return valor double del saldo
    */
    public double estado() { return getSaldo(); }
    
    /**
    * Realiza ingreso en cuenta si cantidad positiva.
    * @param cantidad cantidad a ingresar
    * @throws Exception si cantidad negativa
    */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0) throw new Exception("No se puede ingresar una cantidad negativa");
        setSaldo(getSaldo() + cantidad);
    }
    
    /**
    * Realiza retiro si saldo suficiente y cantidad positiva.
    * @param cantidad cantidad a retirar
    * @throws Exception si negativa o saldo insuficiente
    */
    public void retirar(double cantidad) throws Exception {
        if (cantidad <= 0) throw new Exception("No se puede retirar una cantidad negativa");
        if (estado() < cantidad) throw new Exception("No se hay suficiente saldo");
        setSaldo(getSaldo() - cantidad);
    }
}