package model.dao;

import java.util.List;

import model.entities.Servico;

public interface IServicoDAO {
     public int cadastrarServico(
        String nome,
        Double preco,
        Double taxaDeslocamento,
        String descricao,
        Integer duracao
    );

    public List<Servico> listarTodos();
}
