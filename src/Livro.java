public class Livro extends Produto implements Transportavel{
    private final int numPaginas;

    Livro(Double preco, String descricao, String marca, int numPaginas){
        super(preco, descricao, marca);
        this.numPaginas = numPaginas;
    }

    @Override
    public Double getPeso() {

        return numPaginas * 0.002;
    }
}
