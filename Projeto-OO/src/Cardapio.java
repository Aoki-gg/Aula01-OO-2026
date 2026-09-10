import java.util.ArrayList;

public class Cardapio {
    private ArrayList<Produto> cardapio;

    //Construtor do objeto
    public Cardapio(){
        this.cardapio = new ArrayList<>();
    }

    
    //Metodos do Objeto
    public boolean adicionarProduto(String nome, double preco){
        if (ValidarAdicaoProduto(nome)) {
            int codigoProduto = this.gerarCodigoProduto();
            this.cardapio.add(new Produto(codigoProduto, nome, preco));
            return true;
        }
        
        return false;
    }

    public boolean removerProduto(int codigo){
        Produto produto = this.buscarProduto(codigo);
        
        if (produto == null){
            return false;
        }

        cardapio.remove(produto);

        return true;
    }

    public boolean aplicarDesconto(int codigo, double valor){
        Produto produto = this.buscarProduto(codigo);

        if (produto == null || valor <= 0){
            return false;
        }
        
        produto.setPreco(valor);
        
        return true;
    }

    public Produto buscarProduto(int codigo){
        for(Produto produto : this.cardapio){
            if (produto.getCodigo() == codigo){
                return produto;
            }
        }
        return null;
    }

    public String toString(){
        String str= "// Cardapio do IF //\n";
        for (Produto produto : this.cardapio){
            str += "Codigo: " + produto.getCodigo();
            str += " | " + produto.getNome();
            str +=" | Preco: " + produto.getPreco() + "\n";
        }

        str += "// Cardapio do IF //\n" ;

        return str;
    }


    //Metodos auxiliares
    private boolean ValidarAdicaoProduto(String nome){
        for(Produto produto : this.cardapio){
            if (produto.getNome().equals(nome)){
                return false;
            }
        }

        return true;
    }

    private int gerarCodigoProduto(){
        if (cardapio.size() == 0) {
            return 1;
        }

        else{
            return cardapio.get(cardapio.size()-1).getCodigo() + 1;
        }
    }
}
