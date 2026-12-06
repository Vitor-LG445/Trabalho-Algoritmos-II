package gui;
import java.net.URL;
import java.util.ResourceBundle;

import model.dao.ClienteDAO;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextField;

// adicionados
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Locale;

import javafx.scene.control.Alert;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.layout.StackPane;

public class MainViewController implements Initializable{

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

    // Grade da agenda
    @FXML private ScrollPane scrollAgenda;

    @FXML private VBox colunaHorarios;

    @FXML private GridPane agendaGrid;

    @FXML private ScrollPane scrollServicos;

    @FXML private ScrollPane scrollPrestadores;

    @FXML private ScrollPane scrollClientes;

    //Adicionado 

    @FXML private TabPane abasPrincipal;
    @FXML private Tab tabAgenda;
    @FXML private Tab tabCliente;
    @FXML private Tab tabServico;
    @FXML private Tab tabPrestador;
    @FXML private ComboBox<Integer> comboDia;
    @FXML private TextField campoNomeCli;
    @FXML private TextField campoCpfCli;
    @FXML private TextField campoEmailCli;
    @FXML private TextField campoDddCli;
    @FXML private TextField campoTelefoneCli;
    @FXML private TextField campoCidadeCli;
    @FXML private TextField campoRuaCli;
    @FXML private TextField campoNumeroCli;
    @FXML private TextField campoReferenciaCli;
    @FXML private TextField campoNomeServ;
    @FXML private TextField campoPrecoServ;
    @FXML private TextArea  campoDescricaoServ;
    @FXML private TextField campoDuracaoServ;
    @FXML private TextField campoTaxaServ;
    @FXML private TextField campoNomePrest;
    @FXML private TextField campoCpfPrest;
    @FXML private TextField campoEmailPrest;
    @FXML private TextField campoDddPrest;
    @FXML private TextField campoTelefonePrest;

    //Cabechalho cadastro CLiente
    // @FXML private TextField txtCadNomeCli;

    private ClienteDAO cliDAO = new ClienteDAO();

    @Override 
    @FXML public void initialize(URL url, ResourceBundle rb) {
        // Executa o que que estiver dentro ao iniciar
    }

    // Ações do menu lateral
    @FXML private void abrirCadastroCliente() {
        // TODO: abrir tela ou modal de cadastro de cliente
    }

    @FXML private void abrirCadastroServico() {
        // TODO: abrir tela ou modal de cadastro de serviço
    }

    @FXML
    private void abrirCadastroPrestador() {
        // TODO: abrir tela ou modal de cadastro de prestador
    }
    
    /* 
    @FXML
    private void confirmarCadastroClinete(){
        // Teste para mostrar o que é para acontecer aqui
        
        String nome = txtCadNomeCli.getText();
        
        cliDAO.cadastrarCliente( nome, null, null, null, null);
        
    }
    */
   
    // Ações de data
    @FXML
    private void alternarSeletorData() {
        boolean exibir = !painelSeletorData.isVisible();
        painelSeletorData.setVisible(exibir);
        painelSeletorData.setManaged(exibir);
    }

    @FXML
    private void confirmarData() {
        // TODO: atualizar data selecionada, lblAnoAtual, btnSelecionarData e recarregar agendaGrid
        alternarSeletorData();
    }

    private static final String[] MESES = {
        "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
        "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"
    };

    private LocalDate dataSelecionada = LocalDate.now();

    @FXML
    private void atualizarDiasDisponiveis(){
        
    }
    
}
