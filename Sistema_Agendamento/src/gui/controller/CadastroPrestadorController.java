package gui.controller;

import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.dao.PrestadorDAO;
import model.entities.Servico;

import model.dao.IPrestadorDAO;

public class CadastroPrestadorController {

    @FXML private TextField campoNome;
    @FXML private TextField campoCpf;
    @FXML private TextField campoEmail;
    @FXML private TextField campoDdd;
    @FXML private TextField campoTelefone;

    @FXML
    private void salvar() {
        if (campoNome.getText().isBlank() || campoCpf.getText().isBlank()) {
            new Alert(Alert.AlertType.WARNING, "Preencha ao menos nome e CPF.").showAndWait();
            return;
        }

        try {
            String nome = campoNome.getText();
            String cpf = campoCpf.getText();
            String email = campoEmail.getText();
            String ddd = campoDdd.getText();
            String numero = campoTelefone.getText();

            IPrestadorDAO dao = new PrestadorDAO();
            
            // Passando valores padrão para disponibilidade (true) e lista vazia de serviços
            dao.cadastrarPrestador(nome, cpf, email, ddd, numero, new ArrayList<Servico>());

            new Alert(Alert.AlertType.INFORMATION, "Prestador salvo com sucesso!").showAndWait();
            fechar();
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Erro ao salvar: " + e.getMessage()).showAndWait();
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
