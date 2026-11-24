package model.entities;

import java.util.ArrayList;

public class Cliente extends Pessoa{
    private Endereco endereco;
    

    public Cliente(Integer id, String nome, String cpf, String email, ArrayList<Telefone> telefones, Endereco endereco){
        super(id, nome, cpf, email, telefones);
        this.endereco = endereco;
    }

    public Endereco getEndereco(){
        return endereco;
    }

    public void setEndereco(Endereco novoEndereco){
        endereco = novoEndereco;
    }
}
