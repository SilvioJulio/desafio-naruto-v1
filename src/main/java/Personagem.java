import java.util.HashMap;
import java.util.Map;


public abstract class Personagem implements NinjaInterface {
    private String nome;
    private Map<String, Jutsu> jutsus = new HashMap<>();
    private int chakra;
    private int vida;

    public Personagem(String nome, Map<String, Jutsu> jutsus, int chakra, int vida) {
        this.nome = ValidadorPersonagem.validarNome(nome, "nome");
        this.chakra = ValidadorPersonagem.validarChakra(chakra);
        this.vida = ValidadorPersonagem.validarVida(vida);
        this.jutsus = ValidadorPersonagem.validarMapaJutsus(jutsus, 100);
    }


   // Construtor alternativo para compatibilidade com os testes antigos
    public Personagem(String nome, int chakra, int vida) {
        this(nome, new HashMap<>(), chakra, vida); // Chama o construtor acima passando um mapa vazio
    }


    // Método para adicionar Jutsu usando a nova classe
    public void adicionarJutsu(String nome, Jutsu jutsu) {
        this.jutsus.put(nome, jutsu);
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public int getChakra() { return chakra; }
    public void setChakra(int chakra) { this.chakra = Math.max(0, chakra); }
    public int getVida() { return vida; }
    public void setVida(int vida) { this.vida = Math.max(0, vida); }
    public Map<String, Jutsu> getJutsus() { return jutsus; }

}
