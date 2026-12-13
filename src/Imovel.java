import java.time.LocalDate;
import java.util.ArrayList;

public abstract class Imovel {
    protected LocalDate dataConstrucao;
    protected CategoriaImovel categoria;
    protected StatusImovel status;
    protected Double valorSugerido;
    protected Endereco endereco;
    protected ArrayList<ClienteProprietario> proprietarios;
    protected Double valorRealFechado;
    protected Double valorDestinadoImobiliaria;
    protected LocalDate dataDisponibilizacao;
    protected LocalDate dataConclusao;
    protected ClienteUsuario clienteUsuario;

    public Imovel(LocalDate dataConstrucao, CategoriaImovel categoria,
                  StatusImovel status, Endereco endereco,
                  Double valorSugerido, LocalDate dataDisponibilizacao) {

        this.dataConstrucao = dataConstrucao;
        this.categoria = categoria;
        this.status = status;
        this.endereco = endereco;
        this.valorSugerido = valorSugerido;
        this.dataDisponibilizacao = dataDisponibilizacao;
        this.proprietarios = new ArrayList<>();
    }

    // Adiciona um proprietário ao imóvel
    public void adicionarProprietario(ClienteProprietario proprietario) {
        if (proprietario != null && !proprietarios.contains(proprietario)) {
            proprietarios.add(proprietario);
            proprietario.adicionarImovel(this);
        }
    }

    // Registra a conclusão de uma negociação
    public void concluirNegociacao(StatusImovel novoStatus,
                                   ClienteUsuario usuario,
                                   Double valorReal,
                                   Double valorImobiliaria) {

        if (novoStatus != StatusImovel.VENDIDO &&
            novoStatus != StatusImovel.LOCADO) {
            throw new IllegalArgumentException("Status de negociação inválido.");
        }

        if (usuario == null || valorReal == null || valorReal <= 0 ||
            valorImobiliaria == null || valorImobiliaria < 0) {
            throw new IllegalArgumentException("Dados da negociação inválidos.");
        }

        this.status = novoStatus;
        this.clienteUsuario = usuario;
        this.valorRealFechado = valorReal;
        this.valorDestinadoImobiliaria = valorImobiliaria;
        this.dataConclusao = LocalDate.now();
    }

    public LocalDate getDataConstrucao() {
        return dataConstrucao;
    }

    public CategoriaImovel getCategoria() {
        return categoria;
    }

    public StatusImovel getStatus() {
        return status;
    }

    public Double getValorSugerido() {
        return valorSugerido;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public ArrayList<ClienteProprietario> getProprietarios() {
        return new ArrayList<>(proprietarios);
    }

    public Double getValorRealFechado() {
        return valorRealFechado;
    }

    public Double getValorDestinadoImobiliaria() {
        return valorDestinadoImobiliaria;
    }

    public LocalDate getDataDisponibilizacao() {
        return dataDisponibilizacao;
    }

    public LocalDate getDataConclusao() {
        return dataConclusao;
    }

    public ClienteUsuario getClienteUsuario() {
        return clienteUsuario;
    }
}
