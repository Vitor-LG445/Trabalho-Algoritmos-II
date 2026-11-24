package model.entities;

public class Endereco {
    private Integer id;
    private String cidade;
    private String rua;
    private String numero;
    private String referencia;

    public Endereco(Integer id, String cidade, String rua, String numero, String referencia){
        this.id = id;
        this.cidade = cidade;
        this.rua = rua;
        this.numero = numero;
        this.referencia = referencia;
    }

    public Integer getIdEndereco(){
        return id;
    }

    public void setIdEndereco(Integer novoId){
        id = novoId;
    }

    public String getCidade(){
        return cidade;
    }

    public void setCidade(String novaCidade){
        cidade = novaCidade;
    }

    public String getRua(){
        return rua;
    }

    public void setRua(String novaRua){
        rua = novaRua;
    }

    public String getNumero(){
        return numero;
    }

    public void setNumero(String novoNumero){
        numero = novoNumero;
    }

    public String getReferencia(){
        return referencia;
    }

    public void setReferencia(String novaReferencia){
        referencia = novaReferencia;
    }
}
