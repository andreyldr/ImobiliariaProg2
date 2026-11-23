import java.time.LocalDate;

public class SalaComercial extends Imovel {
    private double areaMetrosQuadrados;
    private int quantidadeBanheiros;
    private int quantidadeComodos;

    public SalaComercial(LocalDate dataConstrucao, StatusImovel status, Endereco endereco, double valorSugerido, LocalDate dataDisponibilizacao, double areaMetrosQuadrados, int quantidadeBanheiros, int quantidadeComodos) {
        super(dataConstrucao, CategoriaImovel.SALA_COMERCIAL, status, endereco, valorSugerido, dataDisponibilizacao);
        this.areaMetrosQuadrados = areaMetrosQuadrados;
        this.quantidadeBanheiros = quantidadeBanheiros;
        this.quantidadeComodos = quantidadeComodos;
    }

    public double getAreaMetrosQuadrados() {
        return areaMetrosQuadrados;
    }

    public int getQuantidadeBanheiros() {
        return quantidadeBanheiros;
    }

    public int getQuantidadeComodos() {
        return quantidadeComodos;
    }
}
