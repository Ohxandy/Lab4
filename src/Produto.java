public class Produto implements Vendavel{
    private Double preco;
    private String descricao;
    private final String marca;

    Produto(Double preco, String descricao, String marca){
        setPreco(preco);
        this.descricao = descricao;
        this.marca = marca;
    }

    public final void setPreco(Double preco){
        validarPreco(preco);
        this.preco = preco;
    }

    private void setDescricao(String descricao){
        this.descricao = descricao;
    }

    private void validarPreco(Double preco){
        if (preco == null || preco < 0) {
            throw new IllegalArgumentException("Preço inválido");
        }
    }

    public Double getPreco(){
        return this.preco;
    }
    public String getDescricao() {
        return this.descricao;
    }

}
