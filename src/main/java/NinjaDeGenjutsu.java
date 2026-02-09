import java.util.Map;
import java.util.Random;

public class NinjaDeGenjutsu extends Personagem implements NinjaInterface {


    public NinjaDeGenjutsu(String nome, Map<String, Integer> jutsus, int chakra, int vida) {
        super(nome, jutsus, chakra, vida);
    }

    @Override
    public void usarJutsu(String nomeJutsu, Personagem inimigo) {
        if(getChakra() >= 10 && getVida()>0) {
            System.out.println(getNome() + "usar Tauhutsu: " + nomeJutsu + "!");
            setChakra(getChakra() - 10);

            if (!inimigo.desviar()) {
                int dano = getJutsus().getOrDefault(nomeJutsu, 10);
                inimigo.setVida(inimigo.getVida() - dano);
                System.out.println("Dano causado:" + dano);
            }
        } else {
            System.out.println(getNome()+"não pode mais atacar (sem chakra ou vida)!");
        }

    }

    @Override
    public boolean desviar() {
        boolean sucesso = new Random().nextInt(10)>7;
        if (sucesso) System.out.println(getNome()+ "usou Substituição e desviou! ");
        return sucesso;
    }
}
