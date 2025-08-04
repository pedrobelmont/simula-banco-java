package com.mycompany.mateus;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class Screntrasations {

    public static ScrollPane criarTelaExtrato(GerenciadorBancoDados dbManager, Runnable acaoVoltar) {
        // VBox principal que organiza todos os elementos verticalmente
        VBox layoutExtrato = new VBox(15);
        layoutExtrato.setPadding(new Insets(20));
        layoutExtrato.setAlignment(Pos.TOP_CENTER);
        layoutExtrato.setStyle("-fx-background-color: #F8F8F8;");

        Button voltarButton = new Button("‹ Voltar para o Início");
        // Remove o fundo e estiliza como um link
        voltarButton.setStyle("-fx-background-color: transparent; -fx-font-size: 16px; -fx-text-fill: #EC3B3A; -fx-font-weight: bold;");
        // Define a ação do botão para executar a função que foi passada como parâmetro
        voltarButton.setOnAction(e -> acaoVoltar.run());

        // HBox para alinhar o botão de voltar à esquerda
        HBox header = new HBox(voltarButton);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(0, 0, 10, 0));

        // --- Título da Tela ---
        Label titulo = new Label("Extrato de Transações");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 24));

        // --- Lista de Transações ---
        // VBox para conter os itens da lista
        VBox listaTransacoesBox = new VBox(10);
        // Busca a lista de transações usando o gerenciador de banco de dados
        List<Transacao> transacoes = dbManager.buscarTodasTransacoes();

        if (transacoes.isEmpty()) {
            // Se não houver transações, mostra uma mensagem
            Label info = new Label("Nenhuma transação encontrada.");
            info.setStyle("-fx-font-size: 16px;");
            listaTransacoesBox.getChildren().add(info);
        } else {
            // Se houver transações, formata e exibe cada uma delas
            NumberFormat formatadorMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

            for (Transacao t : transacoes) {
                // Cria os labels para descrição, valor e data
                Label descricaoLabel = new Label(t.descricao());
                descricaoLabel.setFont(Font.font("System", FontWeight.BOLD, 16));

                Label valorLabel = new Label(formatadorMoeda.format(t.valor()));
                valorLabel.setFont(Font.font("System", FontWeight.NORMAL, 16));
                // Pinta o valor de verde para positivo e vermelho para negativo
                valorLabel.setTextFill(t.valor() >= 0 ? Color.GREEN : Color.RED);

                Label dataLabel = new Label(t.data());
                dataLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #666;");

                VBox dadosTransacao = new VBox(2, descricaoLabel, dataLabel);
                HBox.setHgrow(dadosTransacao, Priority.ALWAYS); // Faz a descrição ocupar o espaço

                // HBox para organizar um item da lista
                HBox itemBox = new HBox(10, dadosTransacao, valorLabel);
                itemBox.setAlignment(Pos.CENTER_LEFT);
                itemBox.setPadding(new Insets(10));
                itemBox.setStyle("-fx-background-color: white; -fx-background-radius: 8px;");
                listaTransacoesBox.getChildren().add(itemBox);
            }
        }

        // Adiciona todos os componentes ao layout principal
        layoutExtrato.getChildren().addAll(header, titulo, listaTransacoesBox);

        // --- ScrollPane ---
        // Envolve o layout em um ScrollPane para permitir a rolagem
        ScrollPane scrollPane = new ScrollPane(layoutExtrato);
        scrollPane.setFitToWidth(true); // Garante que o conteúdo se ajuste à largura
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER); // Oculta a barra de rolagem horizontal
        scrollPane.setStyle("-fx-background-color: transparent;");

        return scrollPane;
    }
}