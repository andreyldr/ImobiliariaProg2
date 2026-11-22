import java.util.ArrayList;
import java.util.List;

public abstract class Pessoa {
    protected String nome;
    protected String cpf;
    protected Endereco endereco;
    protected List<String> telefonesContato;

    public Pessoa(String nome, String cpf, Endereco endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.telefonesContato = new ArrayList<>();
    }

    public void adicionarTelefone(String telefone) {
        this.telefonesContato.add(telefone);
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public List<String> getTelefonesContato() {
        return telefonesContato;
    }
}
