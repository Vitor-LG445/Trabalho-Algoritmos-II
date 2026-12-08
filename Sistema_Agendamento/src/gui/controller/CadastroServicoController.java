package gui.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.dao.ServicoDAO;
import model.dao.IServicoDAO;

public class CadastroServicoController {

    @FXML private TextField campoNome;
    @FXML private TextField campoPreco;
    @FXML private TextArea campoDescricao;
    @FXML private TextField campoDuracao;
    @FXML private TextField campoTaxa;

    @FXML
    private void salvar() {
        if (campoNome.getText().isBlank()) {
            new Alert(Alert.AlertType.WARNING, "Informe o nome do serviço.").showAndWait();
            return;
        }

        try {
            String nome = campoNome.getText();
            double preco = Double.parseDouble(campoPreco.getText().replace(",", ".").trim());
            String taxaTxt = campoTaxa.getText();
            double taxa = 0;
            if(taxaTxt != null && !taxaTxt.isBlank()){
                taxa = Double.parseDouble(taxaTxt.replace(",", ".").trim());
            }
            String descricao = campoDescricao.getText();
            String duracaoTxt = campoDuracao.getText();
            int duracao = 0;
            if (duracaoTxt != null && !duracaoTxt.isBlank()){
                duracao = Integer.parseInt(duracaoTxt.trim());
            }
            IServicoDAO dao = new ServicoDAO();
            dao.cadastrarServico(nome, preco, taxa, descricao, duracao);

            new Alert(Alert.AlertType.INFORMATION, "Serviço salvo com sucesso!").showAndWait();
            fechar();
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Preço, taxa ou duração inválidos.").showAndWait();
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
