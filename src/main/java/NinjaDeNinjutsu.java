import java.util.Map;

public class NinjaDeNinjutsu extends Personagem implements NinjaInterface{


    public NinjaDeNinjutsu(String nome, Map<String, Integer> jutsus, int chakra, int vida) {
        super(nome, jutsus, chakra, vida);
    }

    @Override
    public void usarJutsu() {
        System.out.println("Aplicando com golpe jutsu de Ninjutsu ");
    }

    @Override
    public void desaviar() {
        System.out.println("desvou do ataqur usando habilidade do Ninjutsu");
    }
}
