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

    public Imovel(LocalDate dataConstrucao, CategoriaImovel categoria, StatusImovel status, Endereco endereco, Double valorSugerido, LocalDate dataDisponibilizacao) {
        this.dataConstrucao = dataConstrucao;
        this.categoria = categoria;
        this.status = status;
        this.valorSugerido = valorSugerido;
        this.endereco = endereco;
        this.proprietarios = new ArrayList<>();
        this.dataDisponibilizacao = dataDisponibilizacao;
    }

    public void concluirNegociacao(StatusImovel novoStatus, ClienteUsuario usuario, Double valorReal, Double valorImobiliaria){
        this.status = novoStatus;
        this.clienteUsuario = usuario;
        this.valorRealFechado = valorReal;
        this.valorDestinadoImobiliaria = valorImobiliaria;
        this.dataConclusao = dataConstrucao;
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
        return proprietarios;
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
