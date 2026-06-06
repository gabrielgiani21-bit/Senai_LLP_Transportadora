import java.util.Scanner;

// Interface Transporte
interface Transporte {
    double calcularFrete(double peso, double altura, double largura, double distancia);
}

// Classe abstrata Veiculo
abstract class Veiculo implements Transporte {
    private int anoFabricacao;
    private String marca;
    private String modelo;
    private String propulsao;

    public int getAnoFabricacao() { return anoFabricacao; }
    public void setAnoFabricacao(int anoFabricacao) { this.anoFabricacao = anoFabricacao; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getPropulsao() { return propulsao; }
    public void setPropulsao(String propulsao) { this.propulsao = propulsao; }
}

// Classe VeiculoTerrestre
class VeiculoTerrestre extends Veiculo {
    private int qtdeRodas;
    private int qtdePortas;
    private String placa;
    private String chassi;

    public int getQtdeRodas() { return qtdeRodas; }
    public void setQtdeRodas(int qtdeRodas) { this.qtdeRodas = qtdeRodas; }

    public int getQtdePortas() { return qtdePortas; }
    public void setQtdePortas(int qtdePortas) { this.qtdePortas = qtdePortas; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getChassi() { return chassi; }
    public void setChassi(String chassi) { this.chassi = chassi; }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return 0;
    }
}

// Classe VeiculoAereo
class VeiculoAereo extends Veiculo {
    private String registroAeronauticoBrasileiro;
    private int qtdeMotores;

    public String getRegistroAeronauticoBrasileiro() { return registroAeronauticoBrasileiro; }
    public void setRegistroAeronauticoBrasileiro(String rab) { this.registroAeronauticoBrasileiro = rab; }

    public int getQtdeMotores() { return qtdeMotores; }
    public void setQtdeMotores(int qtdeMotores) { this.qtdeMotores = qtdeMotores; }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return 0;
    }
}

// Classe VeiculoFluvial
class VeiculoFluvial extends Veiculo {
    private String nrRegistroMarinha;
    private double boca;
    private double caladoAereo;

    public String getNrRegistroMarinha() { return nrRegistroMarinha; }
    public void setNrRegistroMarinha(String nr) { this.nrRegistroMarinha = nr; }

    public double getBoca() { return boca; }
    public void setBoca(double boca) { this.boca = boca; }

    public double getCaladoAereo() { return caladoAereo; }
    public void setCaladoAereo(double caladoAereo) { this.caladoAereo = caladoAereo; }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return 0;
    }
}

// Classe Caminhao
class Caminhao extends VeiculoTerrestre {
    private int qtdeEixos;
    private double capacidade;
    private String carroceria;

    private static final double PRECO_DIESEL = 6.99;

    public int getQtdeEixos() { return qtdeEixos; }
    public void setQtdeEixos(int qtdeEixos) { this.qtdeEixos = qtdeEixos; }

    public double getCapacidade() { return capacidade; }
    public void setCapacidade(double capacidade) { this.capacidade = capacidade; }

    public String getCarroceria() { return carroceria; }
    public void setCarroceria(String carroceria) { this.carroceria = carroceria; }

    // Fórmula: (peso + (altura * largura)) * (distância * preço do diesel[6.99])
    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return (peso + (altura * largura)) * (distancia * PRECO_DIESEL);
    }
}

// Classe Aviao
class Aviao extends VeiculoAereo {
    private double capacidadeCarga;
    private double volumeMaximoDecolagem;
    private double pesoMaximoDecolagem;

    private static final double PRECO_QUEROSENE = 9.99;

    public double getCapacidadeCarga() { return capacidadeCarga; }
    public void setCapacidadeCarga(double capacidadeCarga) { this.capacidadeCarga = capacidadeCarga; }

    public double getVolumeMaximoDecolagem() { return volumeMaximoDecolagem; }
    public void setVolumeMaximoDecolagem(double v) { this.volumeMaximoDecolagem = v; }

    public double getPesoMaximoDecolagem() { return pesoMaximoDecolagem; }
    public void setPesoMaximoDecolagem(double p) { this.pesoMaximoDecolagem = p; }

    // Fórmula: ((peso * pesos) * (altura * largura)) * (distância * preço do querosene[9.99])
    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return ((peso * peso) * (altura * largura)) * (distancia * PRECO_QUEROSENE);
    }
}

// Classe PortaContainer
class PortaContainer extends VeiculoFluvial {
    private double capacidadeCargaTEU;
    private String categoria;

    public double getCapacidadeCargaTEU() { return capacidadeCargaTEU; }
    public void setCapacidadeCargaTEU(double teu) { this.capacidadeCargaTEU = teu; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    // Fórmula: (peso + (altura * largura)) * distancia
    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return (peso + (altura * largura)) * distancia;
    }
}

// Classe principal Transportadora
public class Transportadora {

    public static double calcularFrete(Transporte transporte, double peso, double altura, double largura, double distancia) {
        return transporte.calcularFrete(peso, altura, largura, distancia);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA DE FRETE - TRANSPORTADORA ===");
        System.out.println();

        System.out.print("Informe o peso da encomenda (kg): ");
        double peso = sc.nextDouble();

        System.out.print("Informe a altura da encomenda (m): ");
        double altura = sc.nextDouble();

        System.out.print("Informe a largura da encomenda (m): ");
        double largura = sc.nextDouble();

        System.out.print("Informe a distancia (km): ");
        double distancia = sc.nextDouble();

        Caminhao caminhao = new Caminhao();
        Aviao aviao = new Aviao();
        PortaContainer portaContainer = new PortaContainer();

        double freteCaminhao = calcularFrete(caminhao, peso, altura, largura, distancia);
        double freteAviao = calcularFrete(aviao, peso, altura, largura, distancia);
        double fretePortaContainer = calcularFrete(portaContainer, peso, altura, largura, distancia);

        System.out.println();
        System.out.println("=== PRECOS DE FRETE ===");
        System.out.printf("Caminhao:       R$ %.2f%n", freteCaminhao);
        System.out.printf("Aviao:          R$ %.2f%n", freteAviao);
        System.out.printf("PortaContainer: R$ %.2f%n", fretePortaContainer);
        System.out.println();

        sc.close();
    }
}