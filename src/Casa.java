import java.time.LocalDate;

public class Casa extends Imovel {
    private int quantidadeQuartos;
    private int quantidadeSuites;
    private int quantidadeSalasEstar;
    private int quantidadeSalasJantar;
    private int vagasGaragem;
    private double areaMetrosQuadrados;
    private boolean possuiArmarioEmbutido;
    private String descricao;

    public Casa(LocalDate dataConstrucao, StatusImovel status, Endereco endereco, double valorSugerido, LocalDate dataDisponibilizacao, int quantidadeQuartos, int quantidadeSuites, int quantidadeSalasEstar, int quantidadeSalasJantar, int vagasGaragem, double areaMetrosQuadrados, boolean possuiArmarioEmbutido, String descricao) {
        super(dataConstrucao, CategoriaImovel.CASA, status, endereco, valorSugerido, dataDisponibilizacao);
        this.quantidadeQuartos = quantidadeQuartos;
        this.quantidadeSuites = quantidadeSuites;
        this.quantidadeSalasEstar = quantidadeSalasEstar;
        this.quantidadeSalasJantar = quantidadeSalasJantar;
        this.vagasGaragem = vagasGaragem;
        this.areaMetrosQuadrados = areaMetrosQuadrados;
        this.possuiArmarioEmbutido = possuiArmarioEmbutido;
        this.descricao = descricao;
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
}
