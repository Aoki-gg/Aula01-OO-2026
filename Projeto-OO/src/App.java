
public class App {

    public static void main(String[] Args) {
        // Instanciação e inicialização do objeto
        Restaurante restaurante = new Restaurante();

        restaurante.cadastrarUsuario("Maria", "41854875977", "Maria@gmail.com", "8888888");
        restaurante.cadastrarUsuario("Maria", "41854875977", "Maria2@gmail.com", "9999999");
        restaurante.cadastrarUsuario("Maria", "41854875977", "Maria3@gmail.com", "9999999888");
        restaurante.adicionarItemCardapio( "Coxinha", 2);
        restaurante.adicionarItemCardapio("Risoles", 2);
        restaurante.adicionarItemCardapio("Kibe", 2);
        restaurante.adicionarItemCardapio("Bolinha", 3.55);

        System.out.println(restaurante.mostrarCardapio());

        restaurante.criarPedido("8888888");
        

        restaurante.adicionarItemPedido(1, 1);
        restaurante.adicionarItemPedido(1, 1);
        restaurante.adicionarItemPedido(1, 1);
        restaurante.adicionarItemPedido(1, 1);
        restaurante.adicionarItemPedido(1, 4);
        
        System.out.println(restaurante.mostrarPedido(1));
        System.out.println();
        
        restaurante.criarPedido("9999999");

        restaurante.adicionarItemPedido(2, 2);
        restaurante.adicionarItemPedido(2, 3);
        restaurante.adicionarItemPedido(2, 2);

        System.out.println(restaurante.mostrarPedido(2));

        System.out.println();

        restaurante.criarPedido("9999999888");

        restaurante.adicionarItemPedido(3, 2);
        restaurante.adicionarItemPedido(3, 3);
        restaurante.adicionarItemPedido(3, 2);

        System.out.println(restaurante.mostrarPedido(3));
        System.out.println();



        System.out.println(restaurante.pedidosAbertos());
        
        


    }
}
