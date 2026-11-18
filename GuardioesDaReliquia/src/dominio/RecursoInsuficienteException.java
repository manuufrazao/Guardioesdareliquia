package dominio;
/** Excecao para habilidade sem recurso suficiente. */
public class RecursoInsuficienteException extends IllegalStateException {
    public RecursoInsuficienteException(String mensagem) { super(mensagem); }
}