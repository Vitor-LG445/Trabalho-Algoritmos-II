package model.dao;

import java.util.ArrayList;

import model.entities.Prestador;
import model.entities.Servico;

public interface IPrestadorDAO {
    public int cadastrarPrestador(
        String nome, 
        String cpf, 
        String email, 
        String ddd,
        String telefone,
        ArrayList<Servico> servicos
    );

    public java.util.List<Prestador> listarTodos();

}
