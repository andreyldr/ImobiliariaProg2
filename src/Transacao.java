import java.time.LocalDate;

public class Transacao {
    private static int contadorContratos = 0;

    private int numeroContrato;
    private LocalDate dataTransacao;
    private String formaPagamento;
    private double valorReal;
    private double valorDestinadoImobiliaria;
    private double valorComissaoFuncionario;
    private Imovel imovel;
    private ClienteUsuario cliente;
    private Funcionario funcionario;

    public Transacao(LocalDate dataTransacao, String formaPagamento, double valorReal, double valorDestinadoImobiliaria, Imovel imovel, ClienteUsuario cliente, Funcionario funcionario) {
        this.numeroContrato = ++contadorContratos;
        this.dataTransacao = dataTransacao;
        this.formaPagamento = formaPagamento;
        this.valorReal = valorReal;
        this.valorDestinadoImobiliaria = valorDestinadoImobiliaria;
        this.imovel = imovel;
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.valorComissaoFuncionario = funcionario.calcularValorComissao(valorReal);
    }

    public int getNumeroContrato() {
        return numeroContrato;
    }

    public LocalDate getDataTransacao() {
        return dataTransacao;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public double getValorReal() {
        return valorReal;
    }

    public double getValorDestinadoImobiliaria() {
        return valorDestinadoImobiliaria;
    }

    public double getValorComissaoFuncionario() {
        return valorComissaoFuncionario;
    }

    public Imovel getImovel() {
        return imovel;
    }

    public ClienteUsuario getCliente() {
        return cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }
}
