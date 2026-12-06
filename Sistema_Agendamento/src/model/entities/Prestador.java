package model.entities;

import java.util.ArrayList;

public class Prestador extends Pessoa{
    private boolean disponibilidade;
    private ArrayList<Servico> servicos = new ArrayList<>();

    public Prestador(Integer id, String nome, String cpf, String email, String ddd, String numero){
        super(id, nome, cpf, email, ddd, numero);
    }

    public Prestador(Integer id, String nome, String cpf, String email, String ddd, String numero, ArrayList<Servico> servicos){
        super(id, nome, cpf, email, ddd, numero);
        this.servicos = servicos;
    }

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
