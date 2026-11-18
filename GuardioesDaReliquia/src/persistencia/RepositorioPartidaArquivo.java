package persistencia;
import dominio.Partida;
import java.nio.file.Path;
/** Persistência local versionada da partida. */
public class RepositorioPartidaArquivo implements RepositorioPartida {
    @Override public void salvar(Partida partida, Path arquivo) throws dominio.ArquivoPartidaException {
        // TODO: gravar temporário e substituir destino somente após sucesso.
    }
    @Override public Partida carregar(Path arquivo) throws dominio.ArquivoPartidaException {
        // TODO: validar arquivo completo antes de retornar a partida.
        return null;
    }
}
