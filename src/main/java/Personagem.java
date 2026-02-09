import java.util.HashMap;
import java.util.Map;


public abstract class Personagem implements NinjaInterface {
    private String nome;
    private Map<String, Integer> jutsus;
    private int chakra;
    private int vida;

    public Personagem(String nome, Map<String, Integer> jutsus, int chakra, int vida) {
        this.nome = nome;
        this.jutsus = jutsus;
        this.chakra = chakra;
        this.vida = vida;
    }

    // Método solicitado: Adicionar novo jutsu ao Map
    public void adicionarJutsu(String nome, int dano) {
        this.jutsus.put(nome, dano);
    }

    // Setters corrigidos para VOID (atribuição)
    public void setNome(String nome) { this.nome = nome; }
    public String getNome() { return this.nome; }

    public void setChakra(int chakra) { this.chakra = chakra; }
    public int getChakra() { return this.chakra; }

    public void setVida(int vida) { this.vida = Math.max(0, vida); }
    public int getVida() { return this.vida; }

    public Map<String, Integer> getJutsus() { return jutsus; }

}
