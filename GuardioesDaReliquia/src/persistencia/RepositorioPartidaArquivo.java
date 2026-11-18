package persistencia;

import dominio.*;
import java.io.*;
import java.nio.file.*;

/** Salva a partida em arquivo binario com identificacao de versao. */
public class RepositorioPartidaArquivo implements RepositorioPartida {
    private static final String CABECALHO = "GUARDIOES_DA_RELIQUIA_V1";

    @Override public void salvar(Partida partida, Path arquivo) throws ArquivoPartidaException {
        if (partida == null || arquivo == null) throw new ArquivoPartidaException("Partida ou caminho invalido.");
        Path temporario = arquivo.resolveSibling(arquivo.getFileName() + ".tmp");
        try {
            if (arquivo.getParent() != null) Files.createDirectories(arquivo.getParent());
            try (ObjectOutputStream saida = new ObjectOutputStream(Files.newOutputStream(temporario))) {
                saida.writeObject(CABECALHO);
                saida.writeObject(partida);
            }
            try {
                Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            try { Files.deleteIfExists(temporario); } catch (IOException ignorada) { /* limpeza opcional */ }
            throw new ArquivoPartidaException("Nao foi possivel salvar a partida.", e);
        }
    }

    @Override public Partida carregar(Path arquivo) throws ArquivoPartidaException {
        if (arquivo == null || !Files.exists(arquivo)) throw new ArquivoPartidaException("Arquivo nao encontrado.");
        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(arquivo))) {
            Object cabecalho = entrada.readObject();
            Object objeto = entrada.readObject();
            if (!CABECALHO.equals(cabecalho) || !(objeto instanceof Partida))
                throw new ArquivoPartidaException("Arquivo invalido ou de outra versao.");
            Partida partida = (Partida) objeto;
            if (partida.getJogador() == null || partida.getInimigoAtual() == null || partida.getInventario() == null)
                throw new ArquivoPartidaException("Dados inconsistentes no arquivo.");
            return partida;
        } catch (IOException | ClassNotFoundException e) {
            throw new ArquivoPartidaException("Falha ao carregar a partida.", e);
        }
    }
}