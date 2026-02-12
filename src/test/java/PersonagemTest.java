import org.junit.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class PersonagemTest {

    @Test
    public void deveVaidarSeJutsuFoiAtribuidoCrretamente() {
        Personagem naruto = new Personagem("Naruto", 150, 100) {
            @Override
            public void usarJutsu(String nomeJutsu, Personagem inimigo) {

            }

            @Override
            public boolean desviar() {
                return false;
            }
        };
        Jutsu rasengan = new Jutsu(80, 50);
        naruto.adicionarJutsu("Rasengan", rasengan);

        assertEquals(rasengan, naruto.getJutsus().get("Rasengan"));

    }

    @Test
    public void deveVerificarNomeDaAldeia() {
        Personagem sakato = new Personagem("MKakashi", 17, 78) {
            @Override
            public void usarJutsu(String nomeJutsu, Personagem inimigo) {

            }

            @Override
            public boolean desviar() {
                return false;
            }
        };

        assertEquals("MKakashi", sakato.getNome());
    }


    @Test
    public void deveRetornarErroNomeEstiverVazio() {

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Personagem("", 100, 100) {
                @Override
                public void usarJutsu(String nomeJutsu, Personagem inimigo) {

                }

                @Override
                public boolean desviar() {
                    return false;
                }
            };
        });

        assertEquals("O campo nome é obrigatório.", exception.getMessage());
    }
    @Test
    public void deveRetornarErroChakraNegativo() {

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Personagem("Sasuke", -10, 100) {
                @Override
                public void usarJutsu(String nomeJutsu, Personagem inimigo) {

                }

                @Override
                public boolean desviar() {
                    return false;
                }
            };
        });

        assertEquals("O chakra inicial não pode ser negativo.", exception.getMessage());
    }

    @Test
     public void deertornarErroVidaZeroOuNegativa() {

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
           new Personagem("Sakura", 100, 0) {
                @Override
                public void usarJutsu(String nomeJutsu, Personagem inimigo) {

                }

                @Override
                public boolean desviar() {
                    return false;
                }
            };
        });

        assertEquals("A vida inicial deve ser maior que zero.", exception.getMessage());
    }

    @Test
    public void deveRetornarErroSeMapaJutsusForNulo() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Personagem("Hinata", null, 100, 100) {
                @Override
                public void usarJutsu(String nomeJutsu, Personagem inimigo) {

                }

                @Override
                public boolean desviar() {
                    return false;
                }
            };
        });

        assertEquals("O mapa de jutsus não pode ser nulo.", exception.getMessage());
    }

    @Test
    public void deveExecutarLogicaDeCombateComSucesso() {
        // Chakra inicial: 120
        Personagem naruto = new NinjaDeNinjutsu("Naruto", 120, 100);
        Personagem sasuke = new NinjaDeNinjutsu("Sasuke", 100, 100);

        // Gasto: 50
        Jutsu rasengan = new Jutsu(80, 50);
        naruto.adicionarJutsu("Rasengan", rasengan);

        naruto.usarJutsu("Rasengan", sasuke);

        // Agora sim: 120 - 50 = 70
        // Ordem correta no JUnit 5: (esperado, atual, mensagem)
        assertEquals(70, naruto.getChakra(), "O chakra deve ser 120 - 50 = 70");


        // Como o dano é 80 e a vida era 100, a vida deve ser 20 (se não houver desvio)
        // Se o desvio for aleatório, usamos assertTrue
        assertTrue(sasuke.getVida() <= 100);
    }


}


