import java.util.ArrayList;
import java.util.List;

public class ClienteUsuario extends Cliente {
    private List<String> fiadores;
    private List<String> indicacoes;

    public ClienteUsuario(String nome, String cpf, Endereco endereco, String email, String sexo, String estadoCivil, String profissao) {
        super(nome, cpf, endereco, email, sexo, estadoCivil, profissao);
        this.fiadores = new ArrayList<>();
        this.indicacoes = new ArrayList<>();
    }

    public void validarRequisitosLocacao() {
        if (fiadores.size() < 1) {
            throw new IllegalStateException("Locacao exige pelo menos 1 fiador.");
        }
        if (indicacoes.size() < 2) {
            throw new IllegalStateException("Locacao exige pelo menos 2 indicacoes.");
        }
    }

    public void adicionarFiador(String fiador) {
        this.fiadores.add(fiador);
    }

    public void adicionarIndicacao(String indicacao) {
        this.indicacoes.add(indicacao);
    }

    public List<String> getFiadores() {
        return fiadores;
    }

    public List<String> getIndicacoes() {
        return indicacoes;
    }
}
