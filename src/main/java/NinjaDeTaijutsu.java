import java.util.Map;
import java.util.Random;

public class NinjaDeTaijutsu extends Personagem {


    public NinjaDeTaijutsu(String nome, Map<String, Integer> jutsus, int chakra, int vida) {
        super(nome, jutsus, chakra, vida);
    }


    @Override
    public void usarJutsu(String nomeJutsu, Personagem inimigo) {
        // Regra 7 e 8: Só ataca se tiver chakra e vida
        if (getChakra() >= 10 && getVida() > 0) {
            System.out.println(getNome() + " usa Taijutsu: " + nomeJutsu + "!");
            setChakra(getChakra() - 10); // Perde chakra ao usar

            if (!inimigo.desviar()) {
                int dano = getJutsus().getOrDefault(nomeJutsu, 10);
                inimigo.setVida(inimigo.getVida() - dano);
                System.out.println("Dano causado: " + dano);
            }
        } else {
            System.out.println(getNome() + " não pode mais atacar (sem chakra ou vida)!");
        }
    }

    @Override
    public boolean desviar() {
        boolean sucesso = new Random().nextBoolean();
        if (sucesso) System.out.println(getNome() + " desviou com agilidade!");
        return sucesso;
    }
}
