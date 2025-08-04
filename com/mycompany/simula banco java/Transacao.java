package com.mycompany.mateus;

// O record 'Transacao' também foi convertido para uma classe final.
public final class Transacao {
    // Campos privados para os dados da transação.
    private final String descricao;
    private final double valor;
    private final String data;

    // Construtor para inicializar todos os campos.
    public Transacao(String descricao, double valor, String data) {
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
    }

    // Métodos "getter" para cada campo.
    public String descricao() {
        return descricao;
    }

    public double valor() {
        return valor;
    }

    public String data() {
        return data;
    }
}
