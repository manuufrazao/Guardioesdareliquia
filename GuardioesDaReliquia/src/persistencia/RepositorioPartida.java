package persistencia;
import dominio.Partida;
import java.nio.file.Path;
public interface RepositorioPartida {
    void salvar(Partida partida, Path arquivo) throws dominio.ArquivoPartidaException;
    Partida carregar(Path arquivo) throws dominio.ArquivoPartidaException;
}
