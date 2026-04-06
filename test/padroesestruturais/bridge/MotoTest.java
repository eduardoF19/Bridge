package padroesestruturais.bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MotoTest {

    @Test
    void deveRetornarFreteMotoComEnvioComum() {
        Envio envio = new EnvioComum();
        Moto moto = new Moto(50.0f);
        moto.setEnvio(envio);
        // Cálculo: 50 * (1 + 0.0) = 50
        assertEquals(50.0f, moto.calcularFrete(), 0.01f);
    }

    @Test
    void deveRetornarFreteMotoComEnvioExpresso() {
        Envio envio = new EnvioExpresso();
        Moto moto = new Moto(50.0f);
        moto.setEnvio(envio);
        // Cálculo: 50 * (1 + 0.2) = 60
        assertEquals(60.0f, moto.calcularFrete(), 0.01f);
    }
}