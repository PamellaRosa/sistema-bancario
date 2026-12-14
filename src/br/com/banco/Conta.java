package br.com.banco;

import java.math.BigDecimal;

public class Conta {

    private int numero;
    private Cliente titular;
    private BigDecimal saldo;

    public Conta(int numero, Cliente titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = BigDecimal.ZERO;
    }

    public int getNumero() {
        // return numero;
        return 0;
    }

    public Cliente getTitular() {
        // return titular;
        return null;
    }

    public boolean depositar(BigDecimal valor) {
        // saldo = saldo.add(valor);
        // return true;
        return false;
    }

    public boolean sacar(BigDecimal valor) {
        // saldo = saldo.subtract(valor);
        // return true;
        return false;
    }

    public BigDecimal consultarSaldo() {
        // return saldo;
        return BigDecimal.ZERO;
    }

    public String descrever() {
        // return "Conta " + numero + " - titular: " + titular.getNome()
        // + " - saldo: " + saldo;
        return null;
    }

}
