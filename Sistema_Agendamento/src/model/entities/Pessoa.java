package model.entities;

import java.util.ArrayList;

public abstract class Pessoa {
    protected Integer id;
    protected String nome;
    protected String cpf;
    protected String email;
    private ArrayList<Telefone> telefones;

    public Pessoa(Integer id, String nome, String cpf, String email, ArrayList<Telefone> telefones){
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefones = telefones;
    }

    public Integer getId(){
        return id;
    }

    public void setId(Integer novoId){
        id = novoId;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String novoNome){
        nome = novoNome;
    }

    public String getCpf(){
        return cpf;
    }

    public void setCpf(String novoCpf){
        cpf = novoCpf;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String novoEmail){
        email = novoEmail;
    }

    public ArrayList<Telefone> getTelefones(){
        return telefones;
    }

    public void addTelefone(Telefone novoTelefone){
        telefones.add(novoTelefone);
    }

    public void removeTelefone(Telefone telefone){
        int index = telefones.indexOf(telefone);
        telefones.remove(index);
    }
}
