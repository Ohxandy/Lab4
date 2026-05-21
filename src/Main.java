public class Main {
    public static void main(String[] args) {
        Transportadora transportadora = new Transportadora();

        Loja lojaDoPix = new LojaPix(transportadora);
        Loja lojaDasCriptos = new LojaCripto(transportadora);

        Livro livro1 = new Livro(50.0, "Numeros inteiros e criptografia", "IMPA", 216);
        lojaDoPix.cadastrar(livro1);

        Carro carro1 = new Carro();
        lojaDoPix.cadastrar(carro1);

        Servico serv1 = new Servico(150.0, "Consultoria Java", 12);
        lojaDasCriptos.cadastrar(serv1);

        System.out.println("\n--- Processando Vendas na Loja Pix ---");
        lojaDoPix.vender("Numeros inteiros e criptografia", "Rua Alface, 123");
        lojaDoPix.vender("Caranga Brabissima", "Av. Brasil, 500");

        System.out.println("\n--- Processando Vendas na Loja Cripto ---");
        lojaDasCriptos.vender("Consultoria Java", "N/A");
    }
}