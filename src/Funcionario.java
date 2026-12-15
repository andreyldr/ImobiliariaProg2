import java.time.LocalDate;
import out.Autenticavel;

public class Funcionario extends Pessoa implements Autenticavel {
    private String telefone;
    private String telefoneCelular;
    private LocalDate dataIngresso;
    private String cargo;
    private double salarioBase;
    private double percentualComissao;
    private double totalComissoesAcumuladas;
    private CredenciaisAcesso credenciais;

    public Funcionario(String nome, String cpf, Endereco endereco, String telefone, String telefoneCelular, LocalDate dataIngresso, String cargo, double salarioBase, double percentualComissao, CredenciaisAcesso credenciais) {
        super(nome, cpf, endereco);
        this.telefone = telefone;
        this.telefoneCelular = telefoneCelular;
        this.dataIngresso = dataIngresso;
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.percentualComissao = percentualComissao;
        this.totalComissoesAcumuladas = 0.0;
        this.credenciais = credenciais;
    }

    public double calcularValorComissao(double valorTransacao) {
        return valorTransacao * (percentualComissao / 100.0);
    }

    public void registrarComissao(double valorComissao) {
        this.totalComissoesAcumuladas += valorComissao;
    }

    public double calcularSalarioTotal() {
        return salarioBase + totalComissoesAcumuladas;
    }

    @Override
    public boolean autenticar(String usuario, String senha) {
        return credenciais != null && credenciais.getUsuario().equals(usuario) && credenciais.getSenhaHash().equals(senha);
    }

    public String getTelefone() {
        return telefone;
    }

    public String getTelefoneCelular() {
        return telefoneCelular;
    }

    public LocalDate getDataIngresso() {
        return dataIngresso;
    }

    public String getCargo() {
        return cargo;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public double getTotalComissoesAcumuladas() {
        return totalComissoesAcumuladas;
    }
}
