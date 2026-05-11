public class Servico implements Vendavel{
    private Double preco;
    private String descricao;
    private int garantiaEmMeses;

    public Servico(Double preco, String descricao, int garantiaEmMeses){
        this.preco = preco;
        this.descricao = descricao;
        this.garantiaEmMeses = garantiaEmMeses;
    }

    public Double getPreco(){
        return this.preco;
    }

    public String getDescricao(){
        return this.descricao;
    }
}