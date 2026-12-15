import java.util.ArrayList;
import java.util.List;

public class Imobiliaria {

    private ImovelDAO imovelDAO;
    private List<ClienteProprietario> proprietarios;
    private List<ClienteUsuario> usuarios;
    private List<Funcionario> funcionarios;

    public Imobiliaria() {
        this.imovelDAO = new ImovelDAO();
        this.proprietarios = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
    }

    // Cadastrar imóvel
    public void cadastrarImovel(Imovel imovel) {
        imovelDAO.cadastrar(imovel);
    }

    // Listar imóveis
    public List<Imovel> listarImoveis() {
        return imovelDAO.listarTodos();
    }

    // Buscar imóveis por status
    public List<Imovel> buscarPorStatus(StatusImovel status) {
        return imovelDAO.buscarPorStatus(status);
    }

    // Buscar imóveis por bairro
    public List<Imovel> buscarPorBairro(String bairro) {
        return imovelDAO.buscarPorBairro(bairro);
    }

    // Atualizar imóvel
    public void atualizarImovel(Imovel antigo, Imovel novo) {
        imovelDAO.atualizar(antigo, novo);
    }

    // Excluir imóvel
    public void excluirImovel(Imovel imovel) {
        imovelDAO.excluir(imovel);
    }

    // Cadastrar proprietário
    public void cadastrarProprietario(ClienteProprietario proprietario) {
        proprietarios.add(proprietario);
    }

    // Cadastrar usuário
    public void cadastrarUsuario(ClienteUsuario usuario) {
        usuarios.add(usuario);
    }

    // Cadastrar funcionário
    public void cadastrarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
    }

    // Listar proprietários
    public List<ClienteProprietario> getProprietarios() {
        return new ArrayList<>(proprietarios);
    }

    // Listar usuários
    public List<ClienteUsuario> getUsuarios() {
        return new ArrayList<>(usuarios);
    }

    // Listar funcionários
    public List<Funcionario> getFuncionarios() {
        return new ArrayList<>(funcionarios);
    }
}
