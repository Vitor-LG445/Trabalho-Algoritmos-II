package model.entities;

public abstract class Pessoa {
    protected Integer id;
    protected String nome;
    protected String cpf;
    protected String email;
    private String ddd;
    private String telefone;

    public Pessoa(Integer id, String nome, String cpf, String email, String ddd, String telefone){
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.ddd = ddd;
        this.telefone = telefone;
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

    public String getDDD(){
        return ddd;
    }

    public void setDDD(String novoDDD){
        ddd = novoDDD;
    }

    public String gettelefone(){
        return telefone;
    }

    public void settelefone(String novotelefone){
        telefone = novotelefone;
    }
}
