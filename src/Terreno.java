import java.time.LocalDate;

public class Terreno extends Imovel {
    private double areaMetrosQuadrados;
    private double largura;
    private double comprimento;
    private String acliveDeclive;

    public Terreno(LocalDate dataConstrucao, StatusImovel status, Endereco endereco, double valorSugerido, LocalDate dataDisponibilizacao, double areaMetrosQuadrados, double largura, double comprimento, String acliveDeclive) {
        super(dataConstrucao, CategoriaImovel.TERRENO, status, endereco, valorSugerido, dataDisponibilizacao);
        this.areaMetrosQuadrados = areaMetrosQuadrados;
        this.largura = largura;
        this.comprimento = comprimento;
        this.acliveDeclive = acliveDeclive;
    }

    public double getAreaMetrosQuadrados() {
        return areaMetrosQuadrados;
    }

    public double getLargura() {
        return largura;
    }

    public double getComprimento() {
        return comprimento;
    }

    public String getAcliveDeclive() {
        return acliveDeclive;
    }
}
