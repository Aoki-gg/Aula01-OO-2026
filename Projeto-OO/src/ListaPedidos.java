import java.util.ArrayList;

public class ListaPedidos{
    private ArrayList<Pedido> pedidos;


    //Construtor do objeto
    public ListaPedidos(){
        this.pedidos = new ArrayList<>();
    }


    //Metodos do objeto
    public String criarPedido(String cpf){
        if (!validarCriacaoPedido(cpf)){
            return "Usuario ja tem um pedido aberto";
        }
        
        int numeroComanda = this.gerarNumeroComanda();

        this.pedidos.add(new Pedido(cpf, numeroComanda));
        
        return "Pedido criado com sucesso";
    }

    public boolean fecharPedido(int comanda){
        Pedido pedido = this.buscarPedido(comanda);
        
        if (pedido == null){
            return false;
        }

        this.pedidos.remove(pedido);

        return true;
    }

    public boolean adicionarItemPedido(int comanda, Produto produto){
        Pedido pedido = this.buscarPedido(comanda);
        
        if (pedido == null){
            return false;
        }

        pedido.adicionarItem(produto);
        return true;
    }

    public boolean removerItemPedido(int comanda, int codigo) {
        Pedido pedido = this.buscarPedido(comanda);
        
        if (pedido == null){
            return false;
        }
        
        Produto produto = pedido.buscarProduto(codigo);

        if (produto == null ){
            return false;
        }

        pedido.removerItem(produto);
        return true;
    }

    public String mostrarPedido(int comanda){
        Pedido pedido = buscarPedido(comanda);

        if(pedido == null) {
            return "Pedido nao encontrado";
        }

        String str = "";
        str += "// Comanda: " + pedido.getNumeroComanda();
        str += " | Usuario: " + pedido.getUsuario();
        str += " //\n";
        str += pedido.toString();
        str += "// Total a pagar: " + pedido.getTotalComanda() + " R$ //";

        return str;
    }

    public String listarPedidos(){
        String str = "";

        for(Pedido pedido: this.pedidos){
            str+= "Comanda: " + pedido.getNumeroComanda() + " Usuario: "+ pedido.getUsuario() + "\n";
        }
        return str;
    }

    public Pedido buscarPedido(int comanda){
        for (Pedido pedido: this.pedidos){
            if (pedido.getNumeroComanda() == comanda){
                return pedido;
            }
        }

        return null;
    }

    
    //Metodos auxiliares
    private boolean validarCriacaoPedido(String cpfUsuario){
        for (Pedido pedido: this.pedidos){
            if (pedido.getUsuario().equals(cpfUsuario)){
                return false;
            }
        }
        
        return true;
    }

    private int gerarNumeroComanda(){
        if (pedidos.size() == 0) {
            return 1;
        }

        else{
            return pedidos.get(pedidos.size()-1).getNumeroComanda() + 1;
        }
    }
}