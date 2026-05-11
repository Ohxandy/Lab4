public class Main {
    public static void main(String[] args) {
        Transportadora transportadora = new Transportadora();
        Loja minhaLoja = new Loja(transportadora);

        // Livro -> transportavel
        Livro livro1 = new Livro(50.0, "Numeros inteiros e criptografia", "IMPA", 216);
        minhaLoja.cadastrar(livro1);

        // Carro -> não transportavel
        Carro carro1 = new Carro();
        minhaLoja.cadastrar(carro1);

        // Testando -> não transportavel
        Servico serv1 = new Servico(150.0, "Consultoria Java", 12);
        minhaLoja.cadastrar(serv1);

        System.out.println("--- Processando Vendas ---");

        // Venda de Livro -> Vai chamar a transportadora
        minhaLoja.vender("Numeros inteiros e criptografia", "Rua Alface, 123");

        // Venda de Carro -> Vai pedir retirada no local
        minhaLoja.vender("Caranga Brabissima", "Av. Brasil, 500");

        // Venda de Serviço -> Vai pedir retirada/execução local
        minhaLoja.vender("Consultoria Java", "N/A");
    }
}