public class LojaCripto extends Loja {

    public LojaCripto(Transportadora transportadora) {
        super(transportadora);
    }

    @Override
    public void receberPagamento() {
        System.out.println("[Pagamento] Carteira destino gerada. Hash da transação confirmada na Blockchain!");
    }
}