import java.util.*;

public class ValidadorPersonagem {

    public static String validarNome(String nome, String campo) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O campo " + campo + " é obrigatório.");
        }
        return nome.trim();
    }

    public static void validarNovoJutsu(String nome, Jutsu jutsu, int totalAtual, int maxEntradas) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome do jutsu não pode ser vazio.");
        if (jutsu == null)
            throw new IllegalArgumentException("O objeto Jutsu não pode ser nulo.");
        if (totalAtual >= maxEntradas)
            throw new IllegalArgumentException("Limite de " + maxEntradas + " jutsus atingido.");

        // Validação de regras de negócio do Jutsu (ex: dano não negativo)
        if (jutsu.getDano() < 0 || jutsu.getDano() > 100) {
            throw new IllegalArgumentException("Dano do jutsu deve estar entre 0 e 100.");
        }
    }
    public static int validarChakra(int chakra) {
        if (chakra < 0) {
            throw new IllegalArgumentException("O chakra inicial não pode ser negativo.");
        }
        return chakra;
    }

    public static int validarVida(int vida) {
        if (vida <= 0) {
            throw new IllegalArgumentException("A vida inicial deve ser maior que zero.");
        }
        return vida;
    }
    public static Map<String, Jutsu> validarMapaJutsus(Map<String, Jutsu> jutsus, int maxEntradas) {
        // O teste espera uma exceção aqui, então não podemos retornar um mapa vazio
        if (jutsus == null) {
            throw new IllegalArgumentException("O mapa de jutsus não pode ser nulo.");
        }

        if (jutsus.size() > maxEntradas) {
            throw new IllegalArgumentException("O mapa excede o limite de " + maxEntradas + " jutsus.");
        }

        // Valida cada item se o mapa não estiver vazio
        for (Map.Entry<String, Jutsu> entry : jutsus.entrySet()) {
            validarNovoJutsu(entry.getKey(), entry.getValue(), 0, maxEntradas + 1);
        }

        return new HashMap<>(jutsus);
    }

}

