import java.time.LocalDate;

public abstract class Imovel {
    protected LocalDate dataConstrucao;
    protected CategoriaImovel categoria;
    protected Double valorSugerido;
    protected Endereco endereco;
    protected ClienteProprietario proprietarios;
    protected Double ValorRealFechado;
    protected Double valorDestinadoImobiliaria;
    protected LocalDate dataDisponibilizacao;
    protected LocalDate dataConclusao;
    protected ClienteUsuario clienteUsuario;
}
