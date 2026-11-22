import java.util.ArrayList;
import java.util.List;

public class ClienteProprietario extends Cliente {
    private List<Imovel> imoveisPropriedade;

    public ClienteProprietario(String nome, String cpf, Endereco endereco, String email, String sexo, String estadoCivil, String profissao) {
        super(nome, cpf, endereco, email, sexo, estadoCivil, profissao);
        this.imoveisPropriedade = new ArrayList<>();
    }

    public void adicionarImovel(Imovel imovel) {
        if (!this.imoveisPropriedade.contains(imovel)) {
            this.imoveisPropriedade.add(imovel);
        }
    }

    public List<Imovel> getImoveisPropriedade() {
        return imoveisPropriedade;
    }
}
