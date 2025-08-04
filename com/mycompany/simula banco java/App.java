package com.mycompany.mateus;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    private Stage primaryStage;
    private Scene scene;
    private GerenciadorBancoDados dbManager;

    // Estilos comuns para o aplicativo
    private final String EstiloBotaoVermelho =
            "-fx-background-color: #EC3B3A;" +
                    "-fx-text-fill: white;" +
                    "-fx-background-radius: 20px;" +
                    "-fx-border-color: #EC3B3A;" +
                    "-fx-border-radius: 20px;" +
                    "-fx-border-width: 1px;" +
                    "-fx-padding: 10px 30px;" +
                    "-fx-font-size: 16px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.0, 0, 1);";

    private final String EstiloBotaoBranco =
            "-fx-background-color: white;" +
                    "-fx-text-fill: #EC3B3A;" +
                    "-fx-background-radius: 20px;" +
                    "-fx-border-color: #EC3B3A;" +
                    "-fx-border-radius: 20px;" +
                    "-fx-border-width: 1px;" +
                    "-fx-padding: 10px 30px;" +
                    "-fx-font-size: 16px;" +
                    "-fx-font-weight: bold;";

    private final String EstiloCampoTexto =
            "-fx-background-radius: 8px; " +
                    "-fx-border-radius: 8px; " +
                    "-fx-border-color: #CCCCCC; " +
                    "-fx-border-width: 1px; " +
                    "-fx-padding: 10px;" +
                    "-fx-font-size: 14px;";

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        this.dbManager = new GerenciadorBancoDados();
        dbManager.inicializarBanco();

        VBox telaLogin = criarTelaLogin();
        scene = new Scene(telaLogin, 390, 720);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Bradesco App Simulado");
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    /**
     * Cria a interface do usuário para a tela de login.
     * @return Um VBox contendo todos os elementos da tela de login.
     */
    private VBox criarTelaLogin() {
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setStyle("-fx-background-color: #F8F8F8;");

        Label titulo = new Label("Acessar minha conta");
        titulo.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");
        VBox.setMargin(titulo, new Insets(0, 0, 40, 0));

        Label usuarioLabel = new Label("Usuário");
        TextField usuarioInput = new TextField("admin");
        usuarioInput.setPromptText("Digite seu usuário");
        usuarioInput.setMaxWidth(280);
        usuarioInput.setStyle(EstiloCampoTexto);

        Label senhaLabel = new Label("Senha");
        PasswordField senhaInput = new PasswordField();
        senhaInput.setText("1234");
        senhaInput.setPromptText("Digite sua senha");
        senhaInput.setMaxWidth(280);
        senhaInput.setStyle(EstiloCampoTexto);

        VBox.setMargin(senhaInput, new Insets(0, 0, 30, 0));

        Button loginButton = new Button("Entrar");
        loginButton.setStyle(EstiloBotaoVermelho);
        loginButton.setOnAction(e -> {
            if (dbManager.verificarLogin(usuarioInput.getText(), senhaInput.getText())) {
                scene.setRoot(criarTelaPrincipal());
            } else {
                exibirAlerta("Erro de Login", "Usuário ou senha inválidos.", "Por favor, verifique seus dados e tente novamente.");
            }
        });

        layout.getChildren().addAll(titulo, usuarioLabel, usuarioInput, senhaLabel, senhaInput, loginButton);
        return layout;
    }

    /**
     * Cria a interface do usuário para a tela principal do aplicativo após o login.
     * @return Um ScrollPane contendo os elementos da tela principal.
     */
    private ScrollPane criarTelaPrincipal() {
        VBox layoutPrincipal = new VBox(20);
        layoutPrincipal.setPadding(new Insets(20, 15, 20, 15));
        layoutPrincipal.setAlignment(Pos.TOP_CENTER);
        layoutPrincipal.setStyle("-fx-background-color: #F8F8F8;");
        Runnable irParaChecagem = () -> {
            // A ação de "voltar" da tela de validação será sempre recriar a tela principal.
            Runnable acaoVoltar = () -> scene.setRoot(criarTelaPrincipal());
            // Chama o método estático da classe ChekCall para criar a nova tela.
            VBox telaChecagem = ChekCall.criarTelaChecagem(dbManager, acaoVoltar);
            scene.setRoot(telaChecagem);
        };

        // Adiciona os componentes do Bradesco primeiro
        layoutPrincipal.getChildren().addAll(BradescoAppNodes.getBradescoAppNodes(irParaChecagem));

        // --- Seção de Nova Transação ---
        VBox secaoTransacao = criarSecaoNovaTransacao();

        // --- Seção de Navegação (Extrato e Sair) ---
        HBox secaoNavegacao = criarSecaoNavegacao();

        layoutPrincipal.getChildren().addAll(secaoTransacao, secaoNavegacao);

        ScrollPane scrollPane = new ScrollPane(layoutPrincipal);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background-color: transparent;");

        return scrollPane;
    }

    /**
     * Cria o bloco visual para registrar uma nova transação.
     * @return Um VBox com os campos e botão para nova transação.
     */
    private VBox criarSecaoNovaTransacao() {
        VBox secao = new VBox(10);
        secao.setPadding(new Insets(20));
        secao.setStyle("-fx-background-color: white; -fx-background-radius: 10px; -fx-border-color: #E0E0E0; -fx-border-radius: 10px;");
        secao.setMaxWidth(380);

        Label titulo = new Label("Registrar Nova Transação");
        titulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField descricaoInput = new TextField();
        descricaoInput.setPromptText("Descrição (ex: Café)");
        descricaoInput.setStyle(EstiloCampoTexto);

        TextField valorInput = new TextField();
        valorInput.setPromptText("Valor (ex: 15.50)");
        valorInput.setStyle(EstiloCampoTexto);

        Button salvarButton = new Button("Salvar Transação");
        salvarButton.setStyle(EstiloBotaoVermelho);
        salvarButton.setMaxWidth(Double.MAX_VALUE);

        salvarButton.setOnAction(e -> {
            try {
                double valor = Double.parseDouble(valorInput.getText());
                if(dbManager.inserirTransacao(descricaoInput.getText(), valor)) {
                    exibirAlerta("Sucesso", "Transação Salva", "Sua transação foi registrada no banco de dados.");
                    descricaoInput.clear();
                    valorInput.clear();
                } else {
                    exibirAlerta("Erro", "Falha ao salvar", "Não foi possível registrar a transação.");
                }
            } catch (Exception ex) {
                exibirAlerta("Erro", "Dados inválidos", "Verifique os dados inseridos.");
            }
        });

        secao.getChildren().addAll(titulo, descricaoInput, valorInput, salvarButton);
        return secao;
    }
    private HBox criarSecaoNavegacao() {
        Button extratoButton = new Button("Ver Extrato");
        extratoButton.setStyle(EstiloBotaoBranco);

        // **MUDANÇA PRINCIPAL AQUI**
        // Agora, a ação do botão chama o método da classe Screntrasations
        extratoButton.setOnAction(e -> {
            // Define a ação de "voltar", que é simplesmente recarregar a tela principal
            Runnable acaoVoltar = () -> scene.setRoot(criarTelaPrincipal());
            // Chama o método estático para criar a tela de extrato
            ScrollPane telaExtrato = Screntrasations.criarTelaExtrato(dbManager, acaoVoltar);
            // Define a nova tela como a tela atual da cena
            scene.setRoot(telaExtrato);
        });

        Button sairButton = new Button("Sair");
        sairButton.setStyle(EstiloBotaoBranco);
        sairButton.setOnAction(e -> scene.setRoot(criarTelaLogin()));

        HBox navegacaoBox = new HBox(15, extratoButton, sairButton);
        navegacaoBox.setAlignment(Pos.CENTER);
        navegacaoBox.setPadding(new Insets(10, 0, 0, 0));
        return navegacaoBox;
    }

    /**
     * Método auxiliar para exibir alertas facilmente.
     */
    private void exibirAlerta(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}
