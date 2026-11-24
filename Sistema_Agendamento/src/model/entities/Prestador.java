package model.entities;


import java.util.ArrayList;

public class Prestador extends Pessoa{
    private boolean disponibilidade;
    private ArrayList<Servico> servicos = new ArrayList<>();

    public Prestador(Integer id, String nome, String cpf, String email, ArrayList<Telefone> telefones){
        super(id, nome, cpf, email, telefones);
    }

    // public public Prestador(Integer id, String nome, String cpf, String email, Servico servicos){
    //     super(id, nome, cpf, email);
    // }

    public void adicionarServico(Servico novoServico){
        servicos.add(novoServico);
    }

    public boolean getDisponibilidade(){
        return disponibilidade;
    }

    public void setDisponibilidade(boolean novoDisponibilidade){
        disponibilidade = novoDisponibilidade;
    }
}
