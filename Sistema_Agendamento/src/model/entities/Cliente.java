package model.entities;

public class Cliente extends Pessoa{
    private String cidade;
    private String rua;
    private String numero;
    private String referencia;
    
    public Cliente(
        Integer id, 
        String nome, 
        String cpf, 
        String email, 
        String ddd, 
        String telefone, 
        String cidade, 
        String rua, 
        String numero,
        String referencia
    ){
        super(id, nome, cpf, email, ddd, telefone);
        this.cidade = cidade;
        this.rua = rua;
        this.numero = numero;
        this.referencia = referencia;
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

    @Override
    public String toString(){
        return nome;
    }
}
