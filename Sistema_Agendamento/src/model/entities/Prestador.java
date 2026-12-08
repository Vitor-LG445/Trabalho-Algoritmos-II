package model.entities;

import java.util.ArrayList;

public class Prestador extends Pessoa{
    private ArrayList<Servico> servicos = new ArrayList<>();

    public Prestador(Integer id, String nome, String cpf, String email, String ddd, String telefone){
        super(id, nome, cpf, email, ddd, telefone);
    }

    public Prestador(Integer id, String nome, String cpf, String email, String ddd, String telefone, ArrayList<Servico> servicos){
        super(id, nome, cpf, email, ddd, telefone);
        this.servicos = servicos;
    }

    public void adicionarServico(Servico novoServico){
        servicos.add(novoServico);
    }

    @Override
    public String toString(){
        return nome;
    }
}
