package com.mycompany.mateus;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Font;

public class ChekCall {

    /**
     * Cria a tela para verificação de token de atendimento.
     * @param dbManager A instância do gerenciador de banco de dados.
     * @param acaoVoltar Ação a ser executada para voltar à tela anterior.
     * @return Um VBox contendo toda a interface da tela de checagem.
     */
    public static VBox criarTelaChecagem(GerenciadorBancoDados dbManager, Runnable acaoVoltar) {
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setStyle("-fx-background-color: #F8F8F8;");

        // --- Botão de Voltar ---
        Button voltarButton = new Button("‹ Voltar");
        voltarButton.setStyle("-fx-background-color: transparent; -fx-font-size: 16px; -fx-text-fill: #EC3B3A; -fx-font-weight: bold;");
        voltarButton.setOnAction(e -> acaoVoltar.run());

        VBox header = new VBox(voltarButton);
        header.setAlignment(Pos.TOP_LEFT);
        header.setPadding(new Insets(0, 0, 20, 0));

        // --- Título ---
        Label titulo = new Label("Validação de Atendimento");
        titulo.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");
        VBox.setMargin(titulo, new Insets(0, 0, 40, 0));

        // --- Campo de Texto para o Token ---
        TextField tokenInput = new TextField();
        tokenInput.setPromptText("Digite o token recebido");
        tokenInput.setMaxWidth(280);
        tokenInput.setStyle(
                "-fx-background-radius: 8px; " +
                        "-fx-border-radius: 8px; " +
                        "-fx-border-color: #CCCCCC; " +
                        "-fx-border-width: 1px; " +
                        "-fx-padding: 10px;" +
                        "-fx-font-size: 14px;"
        );
        VBox.setMargin(tokenInput, new Insets(0, 0, 30, 0));

        // --- Label para mostrar o resultado ---
        Label resultadoLabel = new Label();
        resultadoLabel.setFont(Font.font("System", FontWeight.BOLD, 16));

        // --- Botão de Verificação ---
        Button validarTokenButton = new Button("Verificar Token");
        validarTokenButton.setStyle(
                "-fx-background-color: #EC3B3A;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 20px;" +
                        "-fx-padding: 10px 30px;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;"
        );

        // Define a ação do botão
        validarTokenButton.setOnAction(e -> {
            String token = tokenInput.getText();
            if (token == null || token.isBlank()) {
                exibirAlerta("Erro", "Campo vazio", "Por favor, insira um token para verificar.");
                return;
            }

            // Chama o método que retorna o resultado polimórfico
            ResultadoVerificacao resultado = dbManager.verificarToken(token);

            // --- CORREÇÃO APLICADA AQUI ---
            // O código foi alterado para ser compatível com o Java 11.
            // Primeiro, verificamos o tipo do objeto com 'instanceof'.
            if (resultado instanceof Sucesso) {
                // Se a verificação for verdadeira, fazemos um "cast" explícito
                // para converter o objeto para o tipo 'Sucesso'.
                Sucesso sucesso = (Sucesso) resultado;

                // Agora podemos usar o objeto 'sucesso' para chamar seus métodos.
                resultadoLabel.setText("Token válido. Atendente: " + sucesso.nomeAtendente());
                resultadoLabel.setTextFill(Color.GREEN);
            }
            // Se o resultado não for uma instância de 'Sucesso', ele é uma 'Falha'.
            else {
                // Limpamos o label e mostramos o alerta de erro.
                resultadoLabel.setText("");
                exibirAlerta("Falha na Verificação", "Token Falso", "O token informado é falso ou não existe em nosso sistema.");
            }
        });

        layout.getChildren().addAll(header, titulo, tokenInput, validarTokenButton, resultadoLabel);
        return layout;
    }

    /**
     * Método auxiliar para exibir alertas.
     */
    private static void exibirAlerta(String titulo, String cabecalho, String conteudo) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(cabecalho);
        alert.setContentText(conteudo);
        alert.showAndWait();
    }
}
