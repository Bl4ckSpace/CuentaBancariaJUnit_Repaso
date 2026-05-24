package com.ejercicio;

/**
 * Clase que representa una cuenta bancaria simple.
 * Esta es la clase que deberás probar con JUnit.
 */
public class CuentaBancaria {

    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldoInicial) {
        if (titular == null || titular.isBlank()) {
            throw new IllegalArgumentException("El titular no puede estar vacío.");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        }
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    /**
     * Deposita una cantidad en la cuenta.
     * @throws IllegalArgumentException si la cantidad es <= 0
     */
    public void depositar(double cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a depositar debe ser positiva.");
        }
        saldo += cantidad;
    }

    /**
     * Retira una cantidad de la cuenta.
     * @throws IllegalArgumentException si la cantidad es <= 0
     * @throws IllegalStateException si no hay saldo suficiente
     */
    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a retirar debe ser positiva.");
        }
        if (cantidad > saldo) {
            throw new IllegalStateException("Saldo insuficiente.");
        }
        saldo -= cantidad;
    }

    /**
     * Transfiere dinero a otra cuenta.
     * @throws IllegalArgumentException si la cuenta destino es null
     */
    public void transferir(CuentaBancaria destino, double cantidad) {
        if (destino == null) {
            throw new IllegalArgumentException("La cuenta destino no puede ser null.");
        }
        this.retirar(cantidad);
        destino.depositar(cantidad);
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }
}
