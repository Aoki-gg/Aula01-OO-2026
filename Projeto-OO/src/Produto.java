public class Produto {
    private int codigo;
    private String nome;
    private double preco;


    //Construtor do objeto
    public Produto(int codigo,String nome, double preco){
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

    
    //Getters e Setters
    public int getCodigo(){
        return this.codigo;
    }

    public String getNome(){
        return this.nome;
    }

    public double getPreco(){
        return this.preco;
    }

    public void setPreco(double preco){
        this.preco = preco; 
    }
    

    //Metodos do objeto
    public String toString(){
        String str = "";
        str += "Codigo: " + this.codigo;
        str += " Nome: " + this.nome;
        str += " Preço: " + this.preco;

        return str;
    }
        
}

