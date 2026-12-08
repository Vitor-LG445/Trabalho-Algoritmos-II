package model.dao;

import java.util.List;

import model.entities.Cliente;

public interface IClienteDAO {

    int cadastrarCliente(
        String nome,
        String cpf,
        String email,
        String ddd,
        String telefone,
        String cidade,
        String rua,
        String numero,
        String referencia
    );

    List<Cliente> listarTodos();
}
    
