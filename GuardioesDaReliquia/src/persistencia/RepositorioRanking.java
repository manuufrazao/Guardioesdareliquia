
package persistencia;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Responsavel por salvar, adicionar e consultar o ranking local. */
public class RepositorioRanking {

    /** Adiciona um registro e salva o ranking atualizado. */
    public void adicionar(RegistroRanking registro, Path arquivo) throws IOException {

        // Valida os dados recebidos.
        if (registro == null) {
            throw new IOException("Registro do ranking invalido.");
        }

        if (arquivo == null) {
            throw new IOException("Caminho do ranking invalido.");
        }

        // Recupera os registros existentes.
        List<RegistroRanking> lista = listar(arquivo);

        // Adiciona o novo resultado.
        lista.add(registro);

        // Ordena pela maior pontuacao.
        // Em caso de empate, utiliza o nome em ordem alfabetica.
        ordenarRanking(lista);

        // Cria a pasta de destino, caso ainda nao exista.
        if (arquivo.getParent() != null) {
            Files.createDirectories(arquivo.getParent());
        }

        // Cria um arquivo temporario para proteger o ranking anterior.
        Path temporario = arquivo.resolveSibling(
                arquivo.getFileName() + ".tmp"
        );

        try {

            // Grava a lista atualizada no arquivo temporario.
            try (ObjectOutputStream saida = new ObjectOutputStream(
                    Files.newOutputStream(temporario))) {

                saida.writeObject(lista);
            }

            // Substitui o arquivo antigo somente depois da gravacao.
            try {
                Files.move(
                        temporario,
                        arquivo,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE
                );

            } catch (AtomicMoveNotSupportedException e) {

                // Alternativa quando o sistema nao suporta movimento atomico.
                Files.move(
                        temporario,
                        arquivo,
                        StandardCopyOption.REPLACE_EXISTING
                );
            }

        } catch (IOException e) {

            // Remove o arquivo temporario se ocorrer algum erro.
            try {
                Files.deleteIfExists(temporario);
            } catch (IOException erroLimpeza) {
                e.addSuppressed(erroLimpeza);
            }

            throw new IOException("Nao foi possivel salvar o ranking.", e);
        }
    }

    /** Recupera os registros armazenados no arquivo. */
    public List<RegistroRanking> listar(Path arquivo) throws IOException {

        if (arquivo == null) {
            throw new IOException("Caminho do ranking invalido.");
        }

        // Se ainda nao existe ranking, retorna uma lista vazia.
        if (!Files.exists(arquivo)) {
            return new ArrayList<>();
        }

        try (ObjectInputStream entrada = new ObjectInputStream(
                Files.newInputStream(arquivo))) {

            Object dados = entrada.readObject();

            // Verifica se o objeto recuperado realmente e uma lista.
            if (!(dados instanceof List<?>)) {
                throw new IOException("Formato do ranking invalido.");
            }

            List<?> registrosLidos = (List<?>) dados;
            List<RegistroRanking> ranking = new ArrayList<>();

            // Verifica cada elemento antes de adiciona-lo ao ranking.
            for (Object item : registrosLidos) {

                if (!(item instanceof RegistroRanking)) {
                    throw new IOException("Registro invalido encontrado no ranking.");
                }

                RegistroRanking registro = (RegistroRanking) item;

                // Confere novamente os dados recuperados.
                if (registro.getNome() == null || registro.getNome().isBlank()
                        || registro.getClasse() == null || registro.getClasse().isBlank()
                        || registro.getResultado() == null || registro.getResultado().isBlank()
                        || registro.getPontuacao() < 0) {

                    throw new IOException("Dados inconsistentes no ranking.");
                }

                ranking.add(registro);
            }

            // Garante que o ranking esteja ordenado.
            ordenarRanking(ranking);

            return ranking;

        } catch (ClassNotFoundException e) {

            throw new IOException("Nao foi possivel identificar os dados do ranking.", e);
        }
    }

    /** Ordena o ranking por pontuacao e, em caso de empate, pelo nome. */
    private void ordenarRanking(List<RegistroRanking> lista) {

        lista.sort(
                Comparator.comparingInt(RegistroRanking::getPontuacao)
                        .reversed()
                        .thenComparing(
                                RegistroRanking::getNome,
                                String.CASE_INSENSITIVE_ORDER
                        )
        );
    }
}
