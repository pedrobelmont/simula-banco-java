/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mateus;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node; // Importa Node
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField; // Para a barra de pesquisa "Fale com a BIA"
import javafx.scene.layout.HBox;
import javafx.scene.layout.GridPane; // Para os 6 blocos de serviço
import javafx.scene.layout.VBox;
import javafx.scene.text.Font; // Para tentar simular ícones com fontes
import javafx.scene.shape.Circle; // Para o botão de microfone

import java.util.ArrayList; // Para coletar os nodes
import java.util.List;

public class BradescoAppNodes {

    public static List<Node> getBradescoAppNodes(Runnable onValidationClick) {
        List<Node> nodes = new ArrayList<>();

        // --- Cores e Estilos Base (aproximados) ---
        String corVermelhoBradesco = "#EC3B3A"; 
        String corCinzaClaroFundo = "#F8F8F8"; 
        String corCinzaBorda = "#E0E0E0";    
        String corCinzaTexto = "#666666";    
        String corBrancoBloco = "white";

        HBox biaSearchBox = new HBox(5); 
        biaSearchBox.setAlignment(Pos.CENTER_LEFT);
        biaSearchBox.setPadding(new Insets(10, 15, 10, 15));
        biaSearchBox.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 20px;" +
                "-fx-border-color: " + corCinzaBorda + ";" +
                "-fx-border-radius: 20px;" +
                "-fx-border-width: 1px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.0, 0, 1);" // Sombra
        );
        biaSearchBox.setPrefHeight(45);
        biaSearchBox.setMaxWidth(380); // Largura aproximada

        Label biaText = new Label("Fale com a ");
        biaText.setStyle("-fx-font-size: 16px; -fx-text-fill: #333;");

        Label biaName = new Label("BIA");
        biaName.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: " + corVermelhoBradesco + ";");

        // Simula o ícone de lupa
        Label searchIcon = new Label("\uD83D\uDD0D"); // Lupa (Unicode)
        searchIcon.setStyle("-fx-font-size: 18px; -fx-text-fill: " + corCinzaTexto + ";");
        HBox.setMargin(searchIcon, new Insets(0, 5, 0, 0)); // Margem à direita da lupa

        // Simula o ícone de microfone (usando um círculo e um label dentro)
        VBox micButton = new VBox();
        micButton.setPrefSize(35, 35);
        micButton.setStyle(
                "-fx-background-color: " + corVermelhoBradesco + ";" +
                "-fx-background-radius: 17.5px;" + // Raio para tornar circular
                "-fx-alignment: center;"
        );
        Label micIcon = new Label("\uD83C\uDFA4"); // Microfone (Unicode)
        micIcon.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");
        micButton.getChildren().add(micIcon);
        HBox.setMargin(micButton, new Insets(0, 0, 0, 10)); // Margem à esquerda do microfone

        biaSearchBox.getChildren().addAll(biaText, biaName, new HBox(), searchIcon, micButton); // HBox() para espaçamento
        HBox.setHgrow(new HBox(), javafx.scene.layout.Priority.ALWAYS); // O HBox vazio ocupa o espaço restante

        nodes.add(biaSearchBox);
        VBox.setMargin(biaSearchBox, new Insets(20, 0, 20, 0)); // Margem superior e inferior para a barra de pesquisa

        // --- Blocos de "Meus Bancos" e "Open Finance" ---
        
        HBox topServices = new HBox(15); // Espaçamento entre os HBoxes
        topServices.setAlignment(Pos.CENTER);
        topServices.setPadding(new Insets(0, 15, 0, 15));

        // Bloco "Meus Bancos"
        HBox meusBancosBox = new HBox(5);
        meusBancosBox.setPrefSize(180, 50);
        meusBancosBox.setAlignment(Pos.CENTER_LEFT);
        meusBancosBox.setPadding(new Insets(10));
        meusBancosBox.setStyle(
                "-fx-background-color: " + corBrancoBloco + ";" +
                "-fx-background-radius: 10px;" +
                "-fx-border-color: " + corCinzaBorda + ";" +
                "-fx-border-radius: 10px;" +
                "-fx-border-width: 1px;"
        );
        Label meusBancosIcon = new Label("\uD83C\uDFE6"); // Banco (Unicode)
        meusBancosIcon.setStyle("-fx-font-size: 24px; -fx-text-fill: " + corVermelhoBradesco + ";");
        Label meusBancosText = new Label("Meus Bancos");
        meusBancosText.setStyle("-fx-font-size: 14px; -fx-text-fill: #333;");
        Label arrowIcon1 = new Label(">");
        arrowIcon1.setStyle("-fx-font-size: 16px; -fx-text-fill: " + corCinzaTexto + "; -fx-font-weight: bold;");
        meusBancosBox.getChildren().addAll(meusBancosIcon, meusBancosText, new HBox(), arrowIcon1);
        HBox.setHgrow(new HBox(), javafx.scene.layout.Priority.ALWAYS); // Para empurrar a seta para a direita

        // Bloco "Open Finance"
        HBox openFinanceBox = new HBox(5);
        openFinanceBox.setPrefSize(180, 50);
        openFinanceBox.setAlignment(Pos.CENTER_LEFT);
        openFinanceBox.setPadding(new Insets(10));
        openFinanceBox.setStyle(
                "-fx-background-color: " + corBrancoBloco + ";" +
                "-fx-background-radius: 10px;" +
                "-fx-border-color: " + corCinzaBorda + ";" +
                "-fx-border-radius: 10px;" +
                "-fx-border-width: 1px;"
        );
        Label openFinanceIcon = new Label("\uD83D\uDD04"); // Seta circular (Unicode)
        openFinanceIcon.setStyle("-fx-font-size: 24px; -fx-text-fill: " + corVermelhoBradesco + ";");
        Label openFinanceText = new Label("Open Finance");
        openFinanceText.setStyle("-fx-font-size: 14px; -fx-text-fill: #333;");
        Label arrowIcon2 = new Label(">");
        arrowIcon2.setStyle("-fx-font-size: 16px; -fx-text-fill: " + corCinzaTexto + "; -fx-font-weight: bold;");
        openFinanceBox.getChildren().addAll(openFinanceIcon, openFinanceText, new HBox(), arrowIcon2);
        HBox.setHgrow(new HBox(), javafx.scene.layout.Priority.ALWAYS);

        topServices.getChildren().addAll(meusBancosBox, openFinanceBox);
        nodes.add(topServices);
        VBox.setMargin(topServices, new Insets(10, 0, 10, 0));

        // --- Grade de Serviços (6 blocos) ---
        GridPane servicesGrid = new GridPane();
        servicesGrid.setHgap(15); // Espaçamento horizontal
        servicesGrid.setVgap(15); // Espaçamento vertical
        servicesGrid.setPadding(new Insets(10, 15, 10, 15)); // Padding para a grade

        String[] serviceNames = {
            "Transferências", "Pagamentos",
            "Cartões", "Pix",
            "Empréstimos/\nConsignado", "Investimentos"
        };
        String[] serviceIcons = {
            "\u21C4", // Duas setas (transferência)
            "\uD83D\uDCB3", // Código de barras
            "\uD83D\uDCB3", // Cartão de crédito (reutilizando)
            "\u2728", // Pix (brilho)
            "\uD83D\uDCB2", // Dólar
            "\uD83D\uDCC8"  // Gráfico de linha
        };

        int row = 0;
        int col = 0;
        for (int i = 0; i < serviceNames.length; i++) {
            VBox serviceBlock = new VBox(5); // Espaçamento entre ícone e texto
            serviceBlock.setPrefSize(180, 100); // Tamanho aproximado dos blocos
            serviceBlock.setAlignment(Pos.CENTER);
            serviceBlock.setStyle(
                    "-fx-background-color: " + corBrancoBloco + ";" +
                    "-fx-background-radius: 10px;" +
                    "-fx-border-color: " + corCinzaBorda + ";" +
                    "-fx-border-radius: 10px;" +
                    "-fx-border-width: 1px;"
            );

            Label iconLabel = new Label(serviceIcons[i]);
            iconLabel.setStyle("-fx-font-size: 32px; -fx-text-fill: " + corVermelhoBradesco + ";");

            Label nameLabel = new Label(serviceNames[i]);
            nameLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #333; -fx-text-alignment: center;");
            nameLabel.setWrapText(true); // Para "Empréstimos/Consignado"

            serviceBlock.getChildren().addAll(iconLabel, nameLabel);
            GridPane.setConstraints(serviceBlock, col, row); // Define posição na grade
            servicesGrid.getChildren().add(serviceBlock);

            col++;
            if (col > 1) { // 2 colunas por linha
                col = 0;
                row++;
            }
        }
        nodes.add(servicesGrid);
        VBox.setMargin(servicesGrid, new Insets(10, 0, 10, 0));

        // --- Bloco "Validação de atendimento" ---
        HBox validationBlock = new HBox(10);
        validationBlock.setPrefHeight(70);
        validationBlock.setAlignment(Pos.CENTER_LEFT);
        validationBlock.setPadding(new Insets(10, 15, 10, 15));
        validationBlock.setStyle(
                "-fx-background-color: " + corBrancoBloco + ";" +
                "-fx-background-radius: 10px;" +
                "-fx-border-color: " + corCinzaBorda + ";" +
                "-fx-border-radius: 10px;" +
                "-fx-border-width: 1px;"
        );
        validationBlock.setMaxWidth(380);
        validationBlock.setOnMouseClicked(e -> onValidationClick.run());
        Label phoneIcon = new Label("\uD83D\uDCDE"); // Telefone (Unicode)
        phoneIcon.setStyle("-fx-font-size: 32px; -fx-text-fill: " + corVermelhoBradesco + ";");

        VBox textContent = new VBox(2);
        Label title = new Label("Validação de atendimento");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #333;");
        Label subtitle = new Label("Para uma maior segurança");
        subtitle.setStyle("-fx-font-size: 12px; -fx-text-fill: " + corCinzaTexto + ";");
        textContent.getChildren().addAll(title, subtitle);

        Label arrowIcon3 = new Label(">");
        arrowIcon3.setStyle("-fx-font-size: 20px; -fx-text-fill: " + corCinzaTexto + "; -fx-font-weight: bold;");

        validationBlock.getChildren().addAll(phoneIcon, textContent, new HBox(), arrowIcon3);
        HBox.setHgrow(new HBox(), javafx.scene.layout.Priority.ALWAYS);

        nodes.add(validationBlock);
        VBox.setMargin(validationBlock, new Insets(15, 0, 15, 0));

        // --- Botão "Mais Serviços" ---
        Button maisServicosButton = new Button("Mais Serviços \u2303"); // Seta para cima (Unicode)
        maisServicosButton.setPrefWidth(380); // Largura aproximada
        maisServicosButton.setStyle(
                "-fx-background-color: " + corBrancoBloco + ";" +
                "-fx-text-fill: " + corVermelhoBradesco + ";" +
                "-fx-font-size: 14px;" +
                "-fx-padding: 12px 20px;" +
                "-fx-border-radius: 5px;" +
                "-fx-border-color: " + corCinzaBorda + ";" +
                "-fx-border-width: 1px;" +
                "-fx-cursor: hand;"
        );
        nodes.add(maisServicosButton);
        VBox.setMargin(maisServicosButton, new Insets(10, 0, 20, 0)); // Margem inferior maior

        return nodes;
    }
}