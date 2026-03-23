public class Funcionario implements Autenticavel{

    protected String nome;
    private String senha;
    protected String cargo;

    public Funcionario(String nome, String senha, String cargo) {
        this.nome = nome;
        this.senha = senha;
        this.cargo = cargo;
    }

    @Override
    public boolean autenticar(String senha) {
        return this.senha.equals(senha);
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }
}
