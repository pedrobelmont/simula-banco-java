package com.mycompany.mateus;

// 2. O record 'Sucesso' foi convertido para uma classe final.
public final class Sucesso implements ResultadoVerificacao {
    // Campo privado para armazenar o nome do atendente.
    private final String nomeAtendente;

    // Construtor público para inicializar o campo.
    public Sucesso(String nomeAtendente) {
        this.nomeAtendente = nomeAtendente;
    }

    // Método "getter" público para acessar o nome do atendente.
    public String nomeAtendente() {
        return nomeAtendente;
    }
}
