import java.util.ArrayList;

public abstract class Loja {
    private ArrayList<Vendavel> listaDeVendaveis = new ArrayList<>();
    private Transportadora transportadora;

    public Loja(Transportadora a) {
        this.transportadora = a;
    }

    public void cadastrar(Vendavel v) {
        listaDeVendaveis.add(v);
        System.out.println("Cadastrado: " + v.getDescricao());
    }

    public void vender(String descricao, String endereco) {
        Vendavel itemEncontrado = null;

        for (Vendavel v : listaDeVendaveis) {
            if (v.getDescricao().equalsIgnoreCase(descricao)) {
                itemEncontrado = v;
                break;
            }
        }

        if (itemEncontrado != null) {
            System.out.println("Venda: " + itemEncontrado.getDescricao() + " - R$" + itemEncontrado.getPreco());

            receberPagamento();

            if (itemEncontrado instanceof Transportavel) {
                transportadora.transportar((Transportavel) itemEncontrado, endereco);
            } else {
                System.out.println("Retirada no local para: " + itemEncontrado.getDescricao());
            }

            listaDeVendaveis.remove(itemEncontrado);
        } else {
            System.out.println("Item '" + descricao + "' não encontrado.");
        }
    }

    public abstract void receberPagamento();
}