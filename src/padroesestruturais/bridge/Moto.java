package padroesestruturais.bridge;

public class Moto extends Veiculo {

    public Moto(float valorBase) {
        super(valorBase);
    }

    public float calcularFrete() {
        return this.valorBase * (1 + this.envio.percentualAcrescimo());
    }
}