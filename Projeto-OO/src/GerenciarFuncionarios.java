import java.util.ArrayList;

public class GerenciarFuncionarios {
    private ArrayList<Funcionario> funcionarios;

    public GerenciarFuncionarios(){
        this.funcionarios = new ArrayList<>();
    }


    public boolean cadastrarFuncionario(String nome, String telefone, String email, String cpf, String cargo, String turno, double salario) {
        if (this.validarCadastroFuncionario(email, cpf)) {
            this.funcionarios.add(new Funcionario(nome, telefone, email, cpf, cargo, turno, salario));
            return true;
        }

        return false;
    }

    public Funcionario consultarFuncionario(String cpf) {
        for (Funcionario funcionario : this.funcionarios) {
            if (funcionario.getCpf().equals(cpf)) {
                return funcionario;
            }
        }

        return null;
    }

    public String listarFuncionarios() {
        String str = "";

        for (Funcionario funcionario : this.funcionarios) {
            str += "\n" + funcionario;
        }

        return str;
    }


    //Metodos auxiliares
    private boolean validarCadastroFuncionario(String email, String cpf) {
        for (Funcionario funcionario : this.funcionarios) {
            if (funcionario.getEmail().equals(email) || funcionario.getCpf().equals(cpf)) {
                return false;
            }
        }

        return true;
    }
}
