package model.entities;

public class Cliente extends Pessoa{
    private Endereco endereco;
    
    public Cliente(Integer id, String nome, String cpf, String email, String ddd, String numero, Endereco endereco){
        super(id, nome, cpf, email, ddd, numero);
        this.endereco = endereco;
    }

    public Endereco getEndereco(){
        return endereco;
    }

    public void setEndereco(Endereco novoEndereco){
        endereco = novoEndereco;
    }
}
