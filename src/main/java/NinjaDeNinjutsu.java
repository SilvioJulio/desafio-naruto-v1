import java.util.Random;

public class NinjaDeNinjutsu extends Personagem {


    public NinjaDeNinjutsu(String nome, int chakra, int vida) {
        super(nome, chakra, vida);
    }

    @Override
    public void usarJutsu(String nomeJutsu, Personagem inimigo) {
        Jutsu jutsu = getJutsus().get(nomeJutsu);

        // 1. Validar se conhece o jutsu (Fail-fast)
        if (jutsu == null) {
            System.out.println(getNome() + " tentou um jutsu que não conhece!");
            return;
        }

        // 2. Validar se tem condições de usar (Chakra e Vida)
        if (getChakra() >= jutsu.getConsumoDeChakra() && getVida() > 0) {
            System.out.println(getNome() + " canaliza chakra para o " + nomeJutsu + "!");

            // DESCONTA O CHAKRA AQUI (Sempre que o jutsu é iniciado)
            setChakra(getChakra() - jutsu.getConsumoDeChakra());

            // 3. Lógica de acerto/erro (Independente do chakra)
            if (!inimigo.desviar()) {
                inimigo.setVida(inimigo.getVida() - jutsu.getDano());
                System.out.println("O ataque atingiu em cheio! Dano: " + jutsu.getDano());
            } else {
                System.out.println(inimigo.getNome() + " desviou do ataque!");
            }
        } else {
            System.out.println(getNome() + " não tem chakra suficiente ou está fora de combate!");
        }
    }


    @Override
    public boolean desviar() {
        boolean sucesso = new Random().nextInt(10) > 7;
        if (sucesso) System.out.println(getNome() + " usou um selo de substituição!");
        return sucesso;
    }
}
