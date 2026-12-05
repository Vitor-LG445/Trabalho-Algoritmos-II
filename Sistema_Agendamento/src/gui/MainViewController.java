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
}
