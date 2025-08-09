public class Main {
    public static void main(String[] args) {
        ItemCardapio Lasanha = new ItemCardapio("Lasanha", 79.90);
        ItemCardapio Escondidinho = new ItemCardapio("Escondidinho", 39.00);
        ItemCardapio MacarraoBolonhesa = new ItemCardapio("MacarraoBolonhesa", 55.50);

        Restaurante restaurante = new Restaurante();
        restaurante.adicionaProduto(Lasanha);
        restaurante.adicionaProduto(Escondidinho);
        restaurante.adicionaProduto(MacarraoBolonhesa);

        Pedido pedido = new Pedido("Ana");

        System.out.println("Bem vindo ao Restaurante Mamamia");
        System.out.println("-----------");
        System.out.println("Faça seu pedido");
        System.out.println("-----------");
        System.out.println("1 Listar produtos");
        System.out.println("2 Sair");

        System.out.println("-----------");

        System.out.println("Opção 1 Selecionada");
        System.out.println("-----------");
        System.out.println("Insira seu nome");
        System.out.println("Seu nome é Ana");

        System.out.println("Digite o numero do Item (0 para sair)");
        for (ItemCardapio item : restaurante.getProdutos()) {
            System.out.println(item);
        }

        System.out.println("-----------");
        System.out.println("Produto selecionado com sucesso");
        System.out.println("-----------");
        pedido.adicionaProduto(Escondidinho);
        System.out.println("Pedido Finalizado com sucesso");

        pedido.imprimirNotaFiscal();
        System.out.println("-----------");

    }
}