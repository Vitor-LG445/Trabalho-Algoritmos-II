package model.entities;

public class Cliente extends Pessoa{
    // private Endereco endereco;
    // private Telefone

    public Cliente(Integer id, String nome, String cpf, String email){
        super(id, nome, cpf, email);
    }
}
