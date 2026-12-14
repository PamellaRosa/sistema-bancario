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
        return numero;
    }

    public Cliente getTitular() {
        return titular;
    }

    public boolean depositar(BigDecimal valor) {
         saldo = saldo.add(valor);
         return true;
    }

    public boolean sacar(BigDecimal valor) {
         saldo = saldo.subtract(valor);
         return true;
    }

    public BigDecimal consultarSaldo() {
         return saldo;
    }

    public String descrever() {
         return "Conta " + numero + " - titular: " + titular.getNome()
         + " - saldo: " + saldo;
    }

}
