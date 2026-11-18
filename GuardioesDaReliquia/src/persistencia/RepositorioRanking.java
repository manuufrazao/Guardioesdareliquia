package persistencia;
import java.nio.file.Path;
import java.util.List;
public class RepositorioRanking {
    public void adicionar(RegistroRanking registro, Path arquivo) { /* TODO: gravar ranking. */ }
    public List<RegistroRanking> listar(Path arquivo) {
        // TODO: ordenar pontuação decrescente e aplicar desempate.
        return List.of();
    }
}
