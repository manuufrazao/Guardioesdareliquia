package persistencia;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Guarda o ranking localmente. Em empate, ordena pelo nome. */
public class RepositorioRanking {
    public void adicionar(RegistroRanking registro, Path arquivo) throws IOException {
        List<RegistroRanking> lista = listar(arquivo);
        lista.add(registro);
        lista.sort(Comparator.comparingInt(RegistroRanking::getPontuacao).reversed()
                .thenComparing(RegistroRanking::getNome, String.CASE_INSENSITIVE_ORDER));
        if (arquivo.getParent() != null) Files.createDirectories(arquivo.getParent());
        Path temp = arquivo.resolveSibling(arquivo.getFileName() + ".tmp");
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temp))) { out.writeObject(lista); }
        try { Files.move(temp, arquivo, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
        catch (AtomicMoveNotSupportedException e) { Files.move(temp, arquivo, StandardCopyOption.REPLACE_EXISTING); }
    }

    @SuppressWarnings("unchecked")
    public List<RegistroRanking> listar(Path arquivo) throws IOException {
        if (!Files.exists(arquivo)) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(arquivo))) {
            Object dados = in.readObject();
            if (!(dados instanceof List<?>)) throw new IOException("Ranking invalido.");
            return (List<RegistroRanking>) dados;
        } catch (ClassNotFoundException e) { throw new IOException("Nao foi possivel ler o ranking.", e); }
    }
}