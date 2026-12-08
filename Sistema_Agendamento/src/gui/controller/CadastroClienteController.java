package gui.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import model.dao.ClienteDAO;
import model.dao.IClienteDAO;

public class CadastroClienteController {

    @FXML private TextField campoNome;
    @FXML private TextField campoCpf;
    @FXML private TextField campoEmail;
    @FXML private TextField campoDdd;
    @FXML private TextField campoTelefone;
    @FXML private TextField campoCidade;
    @FXML private TextField campoRua;
    @FXML private TextField campoNumero;
    @FXML private TextField campoReferencia;

    private IClienteDAO cliDAO = new ClienteDAO();

    @FXML
    private void salvar() {
        if (campoNome.getText().isBlank()) {
            new Alert(Alert.AlertType.WARNING, "Preencha ao menos o nome.").showAndWait();
            return;
        }

        try {
            String nome = campoNome.getText();
            String cpf = campoCpf.getText();
            String email = campoEmail.getText();
            String ddd = campoDdd.getText();
            String telefone = campoTelefone.getText();
            String cidade = campoCidade.getText();
            String rua = campoRua.getText();
            String numero = campoNumero.getText();
            String referencia = campoReferencia.getText();

            
            cliDAO.cadastrarCliente(nome, cpf, email, ddd, telefone, cidade, rua, numero, referencia);
            

            new Alert(Alert.AlertType.INFORMATION, "Cliente salvo com sucesso!").showAndWait();
            fechar();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erro ao salvar cliente:\n" + e.getMessage()).showAndWait();
        }
    }

    @FXML
    private void cancelar() {
        fechar();
    }

    private void fechar() {
        ((Stage) campoNome.getScene().getWindow()).close();
    }
}
