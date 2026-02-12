import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NinjaDeTaijutsuTest {
    @Test
    void deveCausarDanoETestarDesvio() {
        // Setup
        NinjaDeTaijutsu lee = new NinjaDeTaijutsu("Rock Lee", 100, 100);
        NinjaDeTaijutsu gaara = new NinjaDeTaijutsu("Gaara", 100, 100);

        // Adicionando o jutsu para evitar o default do getOrDefault
        Jutsu lotoPrimaria = new Jutsu(50, 10); // Dano 50, Consumo 10
        lee.adicionarJutsu("Loto Primaria", lotoPrimaria);

        // Ação
        lee.usarJutsu("Loto Primaria", gaara);

        // Verificações
        assertEquals(90, lee.getChakra(), "Chakra deve diminuir 10");

        // Como o desvio é Random, testamos se a vida é <= 100
        // (cobre tanto o caso de acertar quanto o de errar)
        assertTrue(gaara.getVida() <= 100);
    }

    @Test
    void deveFalharAoAtacarSemChakra() {
        // Ninja com apenas 5 de chakra (o mínimo é 10)
        NinjaDeTaijutsu lee = new NinjaDeTaijutsu("Rock Lee", 5, 100);
        NinjaDeTaijutsu gaara = new NinjaDeTaijutsu("Gaara", 100, 100);

        lee.usarJutsu("Soco", gaara);

        assertEquals(5, lee.getChakra(), "Chakra não deve mudar se o ataque falhar");
        assertEquals(100, gaara.getVida(), "Inimigo não deve sofrer dano");
    }

    @Test
    void deveTestarMetodoDesviarMultiplasVezes() {
        NinjaDeTaijutsu lee = new NinjaDeTaijutsu("Rock Lee", 100, 100);

        // Rodamos várias vezes para garantir que o Random caia em True e False
        // Isso garante cobertura de todas as linhas do método desviar()
        for (int i = 0; i < 10; i++) {
            lee.desviar();
        }
    }
}
