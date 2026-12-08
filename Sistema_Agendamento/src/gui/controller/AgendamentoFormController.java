package gui.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.dao.AgendamentoDAO;
import model.dao.ClienteDAO;
import model.dao.PrestadorDAO;
import model.dao.ServicoDAO;
import model.entities.Cliente;
import model.entities.Prestador;
import model.entities.Servico;
import model.enums.StatusAgendamento;
import model.dao.IAgendamentoDAO;

public class AgendamentoFormController {

    @FXML private Label lblTitulo;
    @FXML private Label lblDataHora;
    @FXML private ComboBox<Cliente> comboCliente;
    @FXML private ComboBox<Prestador> comboPrestador;
    @FXML private ListView<Servico> listServicos;

    private StackPane celulaClicada;
    private String horaTexto;
    private LocalDate dataAgendamento;

    @FXML
    public void initialize() {
        // Permite selecionar mais de um serviço na lista
        listServicos.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        
        // Carrega os dados do banco e joga nos componentes visuais
        comboCliente.setItems(FXCollections.observableArrayList(new ClienteDAO().listarTodos()));
        comboPrestador.setItems(FXCollections.observableArrayList(new PrestadorDAO().listarTodos()));
        listServicos.setItems(FXCollections.observableArrayList(new ServicoDAO().listarTodos()));
    }

    public void configurarDados(StackPane celula, String hora, int colunaDia) {
        this.celulaClicada = celula;
        this.horaTexto = hora;
        lblDataHora.setText("Horário selecionado: " + hora);
    }

    @FXML
    private void salvar() {
        if (comboCliente.getValue() == null || comboPrestador.getValue() == null || listServicos.getSelectionModel().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Preencha o cliente, o prestador e escolha ao menos um serviço.").showAndWait();
            return;
        }

        try {
            Cliente cliente = comboCliente.getValue();
            Prestador prestador = comboPrestador.getValue();
            List<Servico> servicos = listServicos.getSelectionModel().getSelectedItems();

            if(cliente == null || prestador == null){
                throw new RuntimeException("Selecione um cliente e um prestador");
            }

            if(horaTexto == null || horaTexto.isEmpty()){
                throw new RuntimeException("Falha ao pegar o horário");
            }

            LocalDate data = LocalDate.now();
            LocalTime hora = LocalTime.parse(horaTexto);
            
            IAgendamentoDAO dao = new AgendamentoDAO(); 
            dao.cadastrarAgendamento(
                    data, 
                    hora, 
                    StatusAgendamento.EM_ANDAMENTO,
                    cliente, 
                    prestador, // Transforma em List
                    0.0,
                    servicos, 
                    false
            );
            
            // Pinta a célula de azul escuro
            celulaClicada.setStyle("-fx-background-color: #2B3A5A; -fx-border-color: transparent #E4E9F1 #DCE2ED transparent; -fx-border-width: 0 1 1 0; -fx-cursor: hand;");
            
            // Adiciona o nome do cliente na célula
            Label lblNome = new Label(cliente.getNome());
            lblNome.setStyle("-fx-text-fill: #FFFFFF; -fx-font-weight: bold; -fx-font-size: 11px;");
            lblNome.setWrapText(false);
            lblNome.setMaxWidth(Double.MAX_VALUE);
            lblNome.setAlignment(javafx.geometry.Pos.CENTER);
            
            // Salva os detalhes temporários pra quando clicar na célula de novo
            celulaClicada.getProperties().put("agendamento", 
                "Cliente: " + cliente.getNome() + 
                "\nHora: " + horaTexto + 
                "\nPrestador: " + prestador.getNome()
            );
            
            celulaClicada.getChildren().add(lblNome);
            
            fechar();
            
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erro ao salvar: " + e.getMessage()).showAndWait();
        }
    }

    public void configurarDados(StackPane celula, String hora, LocalDate data) {
        this.celulaClicada = celula;
        this.horaTexto = hora;
        this.dataAgendamento = data;
        lblDataHora.setText("Data: " + data + " | Horário: " + hora);
    }

    @FXML
    private void cancelar() {
        fechar();
    }

    private void fechar() {
        ((Stage) lblTitulo.getScene().getWindow()).close();
    }
}