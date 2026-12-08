package gui.controller;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Locale;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MainViewController implements Initializable {

    // Menu lateral
    @FXML private Button btnCadastrarCliente;
    @FXML private Button btnCadastrarServico;
    @FXML private Button btnCadastrarPrestador;

    // Cabeçalho e seletor de data
    @FXML private Label lblAnoAtual;
    @FXML private Button btnSelecionarData;
    @FXML private HBox painelSeletorData;
    @FXML private ComboBox<String> comboMes;
    @FXML private ComboBox<Integer> comboAno;
    @FXML private ComboBox<Integer> comboDia;

    // Grade da agenda
    @FXML private ScrollPane scrollAgenda;
    @FXML private VBox colunaHorarios;
    @FXML private GridPane agendaGrid;

    // Listas (abas do topo)
    @FXML private ScrollPane scrollServicos;
    @FXML private ScrollPane scrollPrestadores;
    @FXML private ScrollPane scrollClientes;

    // Abas
    @FXML private TabPane abasPrincipal;
    @FXML private Tab tabAgenda;
    @FXML private Tab tabCliente;
    @FXML private Tab tabServico;
    @FXML private Tab tabPrestador;



    private static final String[] MESES = {
            "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"
    };

    private LocalDate dataSelecionada = LocalDate.now();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        comboMes.getItems().setAll(MESES);
        int anoAtual = LocalDate.now().getYear();
        for (int a = anoAtual - 2; a <= anoAtual + 3; a++) {
            comboAno.getItems().add(a);
        }
        comboMes.setValue(MESES[dataSelecionada.getMonthValue() - 1]);
        comboAno.setValue(dataSelecionada.getYear());
        atualizarDiasDisponiveis();
        comboDia.setValue(dataSelecionada.getDayOfMonth());
        atualizarBotaoData();
        atualizarLabelAno();
        gerarCelulasAgenda();
    }

    private void gerarCelulasAgenda() {
    for (int row = 0; row < 35; row++) {
        // Aqui Vai calcular a hora baseada na linha (ex: row 0 = 05:00, row 1 = 05:30...)
        int hora = 5 + (row / 2);
        int minuto = (row % 2) * 30;
        String horaTexto = String.format("%02d:%02d", hora, minuto);


        for (int col = 0; col < 7; col++) {
            StackPane cell = new StackPane();
            cell.setMaxHeight(44.0);
            cell.setMinHeight(44.0);
            cell.setPrefHeight(44.0);
            cell.setMaxWidth(Double.MAX_VALUE);
            cell.setMinWidth(0.0);
            cell.setPickOnBounds(true);
            
            // Aparência padrão da célula vazia
            cell.setStyle("-fx-border-color: transparent #E4E9F1 #DCE2ED transparent; -fx-border-width: 0 1 1 0; -fx-background-color: #FFFFFF; -fx-cursor: hand;");

            // Recorta o conteúdo para não vazar da célula
            javafx.scene.shape.Rectangle clip = new javafx.scene.shape.Rectangle();
            clip.widthProperty().bind(cell.widthProperty());
            clip.heightProperty().bind(cell.heightProperty());
            cell.setClip(clip);

            int col_cell = col;
            // Guarda a hora e a coluna na célula para usar no clique
            cell.getProperties().put("hora", horaTexto);
            cell.getProperties().put("diaColuna", col_cell);
            cell.getProperties().put("linha", row);

            // Ação de clique
            cell.setOnMouseClicked(e -> {
                if (cell.getChildren().isEmpty()) {
                    abrirFormularioAgendamento(horaTexto, col_cell, cell);
                } else {
                    abrirDetalhesAgendamento(cell);
                }
            });

            GridPane.setRowIndex(cell, row);
            GridPane.setColumnIndex(cell, col);
            agendaGrid.getChildren().add(cell);
        }
    }
}

    private void abrirFormularioAgendamento(String horaTexto, int col, StackPane cell) {
        // TODO Auto-generated method stub
        abrirJanela("/gui/view/AgendamentoForm.fxml", "Novo Agendamento");
    }

    private void abrirDetalhesAgendamento(StackPane cell) {
        // TODO Auto-generated method stub
        
    }

    // Ações do menu lateral 
    @FXML
    private void abrirCadastroCliente() {
        abrirJanela("/gui/view/CadastroCliente.fxml", "Cadastrar Cliente");
    }

    @FXML
    private void abrirCadastroServico() {
        abrirJanela("/gui/view/CadastroServico.fxml", "Cadastrar Serviço");
    }

    @FXML
    private void abrirCadastroPrestador() {
        abrirJanela("/gui/view/CadastroPrestador.fxml", "Cadastrar Prestador");
    }

    private void abrirJanela(String caminhoFxml, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminhoFxml));
            Parent root = loader.load();

            if (root == null){
                throw new RuntimeException("Caminho não encontrado!");
            }

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(titulo);
            stage.setScene(new Scene(root, 820, 720));
            stage.setResizable(false);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,
                    "Não foi possível abrir a tela de cadastro:\n" + e.getMessage()).showAndWait();
        } catch(RuntimeException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,
                    "Não foi possível abrir a tela de cadastro:\n" + e.getMessage()).showAndWait();
        }
    }

    // Tentativa de resolução do problema da data
    /* 
    private void abrirJanelaAgendamento(String caminhoFxml, String titulo, String hora, String data){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminhoFxml));
            Parent root = loader.load();

            if (root == null){
                throw new RuntimeException("Caminho não encontrado!");
            }

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(titulo);
            stage.setScene(new Scene(root, 820, 720));
            stage.setResizable(false);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,
                    "Não foi possível abrir a tela de cadastro:\n" + e.getMessage()).showAndWait();
        } catch(RuntimeException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,
                    "Não foi possível abrir a tela de cadastro:\n" + e.getMessage()).showAndWait();
        }
    }
*/
    @FXML
    private void alternarSeletorData() {
        boolean exibir = !painelSeletorData.isVisible();
        painelSeletorData.setVisible(exibir);
        painelSeletorData.setManaged(exibir);
    }

    @FXML
    private void atualizarDiasDisponiveis() {
        String mes = comboMes.getValue();
        Integer ano = comboAno.getValue();
        if (mes == null || ano == null) {
            comboDia.getItems().clear();
            return;
        }
        int mesIndex = Arrays.asList(MESES).indexOf(mes) + 1;
        YearMonth ym = YearMonth.of(ano, mesIndex);
        int diasNoMes = ym.lengthOfMonth();
        Integer diaAnterior = comboDia.getValue();
        comboDia.getItems().clear();
        for (int d = 1; d <= diasNoMes; d++) {
            comboDia.getItems().add(d);
        }
        if (diaAnterior != null && diaAnterior <= diasNoMes) {
            comboDia.setValue(diaAnterior);
        }
    }


    @FXML
    private void confirmarData() {
        Integer dia = comboDia.getValue();
        String mes = comboMes.getValue();
        Integer ano = comboAno.getValue();
        if (dia == null || mes == null || ano == null) {
            new Alert(Alert.AlertType.WARNING, "Selecione mês, dia e ano.").showAndWait();
            return;
        }
        int mesIndex = Arrays.asList(MESES).indexOf(mes) + 1;
        dataSelecionada = LocalDate.of(ano, mesIndex, dia);
        atualizarBotaoData();
        atualizarLabelAno();
        alternarSeletorData();
    }

    private void atualizarBotaoData() {
        Locale ptBr = Locale.forLanguageTag("pt-BR");
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MMMM, d  ▾", ptBr);
        String texto = dataSelecionada.format(fmt);
        btnSelecionarData.setText(Character.toUpperCase(texto.charAt(0)) + texto.substring(1));
    }

    private void atualizarLabelAno() {
        lblAnoAtual.setText(String.valueOf(dataSelecionada.getYear()));
    }
}