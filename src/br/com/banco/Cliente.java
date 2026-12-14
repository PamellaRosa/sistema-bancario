package br.com.banco;

public class Cliente {

    private int id;
    private String nome;
    private String cpf;

    public Cliente(int id, String nome, String cpf) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
    }

    public int getId() {
        // return id;
        return 0;
    }

    public String getNome() {
        // return nome;
        return null;
    }

    public String getCpf() {
        // return cpf;
        return null;
    }

    public String descrever() {
        // return "Cliente " + id + " - " + nome + " - CPF " + cpf;
        return null;
    }

}
