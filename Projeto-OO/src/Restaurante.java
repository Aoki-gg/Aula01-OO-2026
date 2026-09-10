

public class Restaurante {

    private GerenciarUsuarios usuarios;
    private GerenciarFuncionarios funcionarios;
    private ListaPedidos pedidos;
    private Cardapio cardapio;
    
    // Construtor do objeto
    public Restaurante() {
        this.usuarios = new GerenciarUsuarios();
        this.funcionarios = new GerenciarFuncionarios();
        this.pedidos = new ListaPedidos();
        this.cardapio = new Cardapio();
    }


    // Métodos relacionados ao Usuario
    public boolean cadastrarUsuario(String nome, String telefone, String email, String cpf) {
        return this.usuarios.cadastrarUsuario(nome, telefone, email, cpf);
    }

    public boolean depositar(String cpf, double valor) {
        return this.usuarios.depositar(cpf, valor);
    }

    public boolean consumir(String cpf, double valor) {
        return this.usuarios.consumir(cpf, valor);
    }

    public Usuario consultarUsuario(String cpf) {
        return this.usuarios.consultarUsuario(cpf);
    }

    public String gerarExtrato(String cpf) {
        return this.usuarios.gerarExtrato(cpf);
    }

    public String listarUsuarios() {
        return this.usuarios.listarUsuarios();
    }


    //Metodos relacionados ao Funcionario
    public boolean cadastrarFuncionario(String nome, String telefone, String email, String cpf, String cargo, String turno, double salario) {
        return this.funcionarios.cadastrarFuncionario(nome, telefone, email, cpf, cargo, turno, salario);
    }

    public Funcionario consultarFuncionario(String cpf) {
        return this.funcionarios.consultarFuncionario(cpf);
    }

    public String listarFuncionarios() {
        return this.funcionarios.listarFuncionarios();
    }


    //Metodos relacionados ao cardapio
    public String adicionarItemCardapio(String nome, double valor){
        if (valor <= 0){
            return "Falha ao cadastrar: Valor invalido";
        }

        boolean produto = this.cardapio.adicionarProduto(nome, valor);

        if (produto == false){
            return "Falha ao cadastrar: Nome do produto ja cadastrado";
        }

        else{
            return "Produto cadastrado com sucesso";
        }
    }

    public boolean removerItemCardapio(int codigo) {
        return this.cardapio.removerProduto(codigo);
    }

    public boolean aplicarDesconto(int codigo, double valor){
        return this.cardapio.aplicarDesconto(codigo, valor);
    }

    public String mostrarCardapio(){
        return this.cardapio.toString();
    }


    //Metodos relacionados aos pedidos
    public String criarPedido(String cpf){
        if (this.consultarUsuario(cpf) == null){
            return "Usuario não encontrado";
        }
        
        return this.pedidos.criarPedido(cpf);
    }

    public boolean fecharPedido(int comanda){
        return this.pedidos.fecharPedido(comanda);
    }

    public String adicionarItemPedido(int comanda, int codigo){
        Produto produtoCardapio = this.cardapio.buscarProduto(codigo);
        
        if (produtoCardapio == null) {
            return "Produto não cadastrado no cardapio";
        }
        
        Pedido pedido = this.buscarPedido(comanda);
        
        if (pedido == null){
            return "Pedido não encontrado";
        }
        
        pedido.adicionarItem(produtoCardapio);
        
        return "Item adicionado ao pedido";
    }

    public boolean removerItemPedido(int comanda, int codigo) {
        return this.pedidos.removerItemPedido(comanda, codigo);
    }

    public String mostrarPedido(int comanda){
        return this.pedidos.mostrarPedido(comanda);
    }

    public String pedidosAbertos(){
        return this.pedidos.listarPedidos();
    }

    public Pedido buscarPedido(int comanda){
        return this.pedidos.buscarPedido(comanda);
    }
}

