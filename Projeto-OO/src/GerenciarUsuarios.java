import java.util.ArrayList;

public class GerenciarUsuarios {
    private ArrayList<Usuario> usuarios;

    public GerenciarUsuarios(){
        this.usuarios = new ArrayList<>();
    }

    public boolean cadastrarUsuario(String nome, String telefone, String email, String cpf) {
        if (this.validarCadastroUsuario(email, cpf)) {
            this.usuarios.add(new Usuario(nome, telefone, email, cpf));
            return true;
        }

        return false;
    }

    public boolean depositar(String cpf, double valor) {
        Usuario usuario = consultarUsuario(cpf);

        if (usuario != null) {
            usuario.addCredito(valor);
            return true;
        }

        return false;
    }

    public boolean consumir(String cpf, double valor) {
        Usuario usuario = consultarUsuario(cpf);

        if (usuario != null && usuario.saldoAtual() >= valor) {
            usuario.consumir(valor);
            return true;
        }

        return false;
    }

    public String gerarExtrato(String cpf) {
        Usuario usuario = consultarUsuario(cpf);

        if (usuario != null) {
            return usuario.gerarExtrato();
        }

        return "";
    }

    public String listarUsuarios() {
        String str = "";

        for (Usuario usuario : this.usuarios) {
            str += "\n" + usuario;
        }

        return str;
    }

    public Usuario consultarUsuario(String cpf) {
        for (Usuario usuario : this.usuarios) {
            if (usuario.getCpf().equals(cpf)) {
                return usuario;
            }
        }

        return null;
    }

    
    //Metodos auxiliares
    private boolean validarCadastroUsuario(String email, String cpf) {
        for (Usuario usuario : this.usuarios) {
            if (usuario.getEmail().equals(email) || usuario.getCpf().equals(cpf)) {
                return false;
            }
        }

        return true;
    }
}
