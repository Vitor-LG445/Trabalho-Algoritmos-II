package model.entities;

public class Telefone {
    private Integer id;
    private String ddd;
    private String numero;

    public Telefone(Integer id, String ddd, String numero){
        this.id = id;
        this.ddd = ddd;
        this.numero = numero;
    }

    public Integer getIdTelefone(){
        return id;
    }

    public void setIdTelefone(Integer novoId){
        id = novoId;
    }

    public String getDDD(){
        return ddd;
    }

    public void setDDD(String novoDDD){
        ddd = novoDDD;
    }

    public String getNumero(){
        return numero;
    }

    public void setNumero(String novoNumero){
        numero = novoNumero;
    }
}
