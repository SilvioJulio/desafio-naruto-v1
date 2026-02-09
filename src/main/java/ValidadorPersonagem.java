import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class ValidadorPersonagem {

    public static String ValidadorNomePersonagem(String nome, String campo) {
        if (nome == null || nome.isEmpty()) {
            throw new RuntimeException("O cmapo:" + campo + " é obrigartório e não pode está vazio");
        }
        return nome;
    }

    public static int ValidarIdadePersonagem(int idade, String campo) {
        if (idade < 0 || idade >= 125) {
            throw new
                    IllegalArgumentException(
                    "O campo \"" + campo + "\" não pode ser menor que 0 nem maior ou igual a 125"
            );
        }

        return idade;
    }

    public static Map<String, Integer> ValidarJutsusPersonagem(
            Map<String, Integer> jutsus,
            String campo,
            int maxNome,
            int maxNivel,
            int maxEntradas) {

        final String nomeCampo = (campo == null || campo.isBlank()) ? "jutsus" : campo;

        if (jutsus == null || jutsus.isEmpty()) {
            return Collections.unmodifiableMap(new LinkedHashMap<>());
        }

        if (maxEntradas >= 0 && jutsus.size() > maxEntradas) {
            throw new IllegalArgumentException(
                    String.format("O campo \"%s\" suporta no máximo %d jutsu(s). Recebidos: %d.",
                            nomeCampo, maxEntradas, jutsus.size())
            );
        }

        Map<String, Integer> out = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> e : jutsus.entrySet()) {
            String key = e.getKey();
            Integer nivel = e.getValue();

            if (key == null) {
                throw new IllegalArgumentException("O campo \"" + nomeCampo + "\" possui jutsu com nome nulo.");
            }

            String nomeJutsu = key.trim();
            if (nomeJutsu.isEmpty()) {
                throw new IllegalArgumentException("O campo \"" + nomeCampo + "\" possui jutsu com nome vazio.");
            }

            if (maxNome > 0 && nomeJutsu.length() > maxNome) {
                throw new IllegalArgumentException(
                        String.format("O campo \"%s\": nome de jutsu \"%s\" excede %d caracteres.",
                                nomeCampo, nomeJutsu, maxNome)
                );
            }

            if (nivel == null) {
                throw new IllegalArgumentException(
                        String.format("O campo \"%s\": nível do jutsu \"%s\" não pode ser nulo.",
                                nomeCampo, nomeJutsu)
                );
            }

            if (nivel < 0) {
                throw new IllegalArgumentException(
                        String.format("O campo \"%s\": nível do jutsu \"%s\" não pode ser negativo.",
                                nomeCampo, nomeJutsu)
                );
            }

            if (maxNivel >= 0 && nivel > maxNivel) {
                throw new IllegalArgumentException(
                        String.format("O campo \"%s\": nível do jutsu \"%s\" não pode exceder %d.",
                                nomeCampo, nomeJutsu, maxNivel)
                );
            }


            out.put(nomeJutsu, nivel);
        }

        return Collections.unmodifiableMap(out);
    }


    public static Map<String, Integer> ValidarJutsusPersonagem(Map<String, Integer> jutsus, String campo) {
        return ValidarJutsusPersonagem(jutsus, campo, 60, 100, 100);
    }


    private static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }

}
