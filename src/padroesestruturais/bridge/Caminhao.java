package padroesestruturais.bridge;

public class Caminhao extends Veiculo {

    private int distanciaKm;

    public Caminhao(float valorBase) {
        super(valorBase);
    }

    public void setDistanciaKm(int distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public float calcularFrete() {
        return this.valorBase * this.distanciaKm * (1 + this.envio.percentualAcrescimo());
    }
}