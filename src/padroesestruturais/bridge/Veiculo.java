package padroesestruturais.bridge;

public abstract class Veiculo {

    protected Envio envio;
    protected float valorBase;

    public Veiculo(float valorBase) {
        this.valorBase = valorBase;
    }

    public void setEnvio(Envio envio) {
        this.envio = envio;
    }

    public void setValorBase(float valorBase) {
        this.valorBase = valorBase;
    }

    public abstract float calcularFrete();
}