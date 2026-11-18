package model.entities;


public class Servico {
    private Integer idServico;
    private String nome;
    private Double preco;
    private String descricao;
    private Integer duracao;
    private Double taxaDeslocamento;

    public Servico(Integer idServico, String nome, Double preco, String descricao, Integer duracao, Double taxaDeslocamento){
        this.idServico = idServico;
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
        this.duracao = duracao;
        this.taxaDeslocamento = taxaDeslocamento;
    }

    public Integer getIdServico(){
        return idServico;
    }

    public void setIdServico(Integer id){
        idServico = id;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String novoNome){
        nome =novoNome;
    }

    public Double getPreco(){
        return preco;
    }

    public void setPreco(Double novoPreco){
        preco = novoPreco;
    }

    public String getDescricao(){
        return descricao;
    }

    public void setDescricao(String novoDescricao){
        descricao = novoDescricao;
    }

    public Integer getDuracao(){
        return duracao;
    }

    public void setDuracao(Integer novoDuracao){
        duracao = novoDuracao;
    }

    public Double getTaxaDeslocamento(){
        return taxaDeslocamento;
    }

}
