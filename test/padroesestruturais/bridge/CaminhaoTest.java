package padroesestruturais.bridge;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CaminhaoTest {

    @Test
    void deveRetornarFreteCaminhaoComEnvioComum() {
        Envio envio = new EnvioComum();
        Caminhao caminhao = new Caminhao(10.0f); // valorBase
        caminhao.setEnvio(envio);
        caminhao.setDistanciaKm(100);
        // Cálculo: 10 * 100 * (1 + 0.0) = 1000
        assertEquals(1000.0f, caminhao.calcularFrete(), 0.01f);
    }

    @Test
    void deveRetornarFreteCaminhaoComEnvioExpresso() {
        Envio envio = new EnvioExpresso();
        Caminhao caminhao = new Caminhao(10.0f);
        caminhao.setEnvio(envio);
        caminhao.setDistanciaKm(100);
        // Cálculo: 10 * 100 * (1 + 0.2) = 1200
        assertEquals(1200.0f, caminhao.calcularFrete(), 0.01f);
    }
}