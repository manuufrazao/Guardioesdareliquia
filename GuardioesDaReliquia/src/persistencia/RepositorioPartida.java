package persistencia;
import dominio.Partida;
import dominio.ArquivoPartidaException;
import java.nio.file.Path;
public interface RepositorioPartida {
    void salvar(Partida partida, Path arquivo) throws ArquivoPartidaException;
    Partida carregar(Path arquivo) throws ArquivoPartidaException;
}