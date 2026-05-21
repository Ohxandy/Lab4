public class LojaPix extends Loja {

    public LojaPix(Transportadora transportadora) {
        super(transportadora);
    }

    @Override
    public void receberPagamento() {
        System.out.println("[Pagamento] Chave PIX gerada. Pagamento recebido via transferência instantânea!");
    }
}