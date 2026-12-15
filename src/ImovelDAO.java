import java.util.ArrayList;
import java.util.List;

public class ImovelDAO {

    private List<Imovel> imoveis;

    public ImovelDAO() {
        this.imoveis = new ArrayList<>();
    }

    public void cadastrar(Imovel imovel) {
        imoveis.add(imovel);
    }

    public List<Imovel> listarTodos() {
        return new ArrayList<>(imoveis);
    }

    public List<Imovel> buscarPorStatus(StatusImovel status) {
        List<Imovel> resultado = new ArrayList<>();

        for (Imovel imovel : imoveis) {
            if (imovel.getStatus() == status) {
                resultado.add(imovel);
            }
        }

        return resultado;
    }

    public List<Imovel> buscarPorBairro(String bairro) {
        List<Imovel> resultado = new ArrayList<>();

        for (Imovel imovel : imoveis) {
            if (imovel.getEndereco() != null &&
                imovel.getEndereco().getBairro()
                .equalsIgnoreCase(bairro)) {

                resultado.add(imovel);
            }
        }

        return resultado;
    }

    public void atualizar(Imovel antigo, Imovel novo) {
        int indice = imoveis.indexOf(antigo);

        if (indice != -1) {
            imoveis.set(indice, novo);
        }
    }

    public void excluir(Imovel imovel) {
        imoveis.remove(imovel);
    }
}
