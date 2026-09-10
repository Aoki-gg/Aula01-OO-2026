import java.util.ArrayList;

public class Pedido {
    private ArrayList<Produto> pedido;
    private String usuario;
    private int numeroComanda;
    private double totalComanda;


    //Construtor do objeto
    public Pedido(String cpfUsuario, int numeroComanda){
        this.usuario = cpfUsuario;
        this.pedido = new ArrayList<>();
        this.numeroComanda= numeroComanda;
    }

    
    //Getters e Setters
    public int getNumeroComanda(){
        return this.numeroComanda;
    }

    public String getUsuario(){
        return this.usuario;
    }

    public double getTotalComanda(){
        return this.totalComanda;
    }

    public ArrayList<Produto> getPedidos() {
        return this.pedido;
    }


    //Metodos do Objeto
    public void adicionarItem(Produto produto){
        pedido.add(produto);
        this.totalComanda += produto.getPreco();
    }

    public void removerItem(Produto produto){
        pedido.remove(produto);
        this.totalComanda -= produto.getPreco();
    }

    public Produto buscarProduto(int codigo){
        for (Produto produto : this.pedido){
            if (produto.getCodigo() == codigo){
                return produto;
            }
        }
    
        return null;
    }

    public String toString(){
        String str = "";

        for(Produto produto: this.pedido) {
            str += produto.getNome();
            str += " | Valor: " + produto.getPreco();
            str += "\n";
        }
        
        return str;
    }
}
