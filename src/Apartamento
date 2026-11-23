import java.time.LocalDate;

public class Apartamento extends Imovel {
    private int quantidadeQuartos;
    private int quantidadeSuites;
    private int quantidadeSalasEstar;
    private int quantidadeSalasJantar;
    private int vagasGaragem;
    private double areaMetrosQuadrados;
    private boolean possuiArmarioEmbutido;
    private String descricao;
    private int andar;
    private double valorCondominio;
    private boolean portaria24h;

    public Apartamento(LocalDate dataConstrucao, StatusImovel status, Endereco endereco, double valorSugerido, LocalDate dataDisponibilizacao, int quantidadeQuartos, int quantidadeSuites, int quantidadeSalasEstar, int quantidadeSalasJantar, int vagasGaragem, double areaMetrosQuadrados, boolean possuiArmarioEmbutido, String descricao, int andar, double valorCondominio, boolean portaria24h) {
        super(dataConstrucao, CategoriaImovel.APARTAMENTO, status, endereco, valorSugerido, dataDisponibilizacao);
        this.quantidadeQuartos = quantidadeQuartos;
        this.quantidadeSuites = quantidadeSuites;
        this.quantidadeSalasEstar = quantidadeSalasEstar;
        this.quantidadeSalasJantar = quantidadeSalasJantar;
        this.vagasGaragem = vagasGaragem;
        this.areaMetrosQuadrados = areaMetrosQuadrados;
        this.possuiArmarioEmbutido = possuiArmarioEmbutido;
        this.descricao = descricao;
        this.andar = andar;
        this.valorCondominio = valorCondominio;
        this.portaria24h = portaria24h;
    }

    public int getQuantidadeQuartos() {
        return quantidadeQuartos;
    }

    public int getQuantidadeSuites() {
        return quantidadeSuites;
    }

    public int getQuantidadeSalasEstar() {
        return quantidadeSalasEstar;
    }

    public int getQuantidadeSalasJantar() {
        return quantidadeSalasJantar;
    }

    public int getVagasGaragem() {
        return vagasGaragem;
    }

    public double getAreaMetrosQuadrados() {
        return areaMetrosQuadrados;
    }

    public boolean isPossuiArmarioEmbutido() {
        return possuiArmarioEmbutido;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getAndar() {
        return andar;
    }

    public double getValorCondominio() {
        return valorCondominio;
    }

    public boolean isPortaria24h() {
        return portaria24h;
    }
}
