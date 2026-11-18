package dominio;
/** Recurso insuficiente para a habilidade. */
public class RecursoInsuficienteException extends IllegalStateException {
    public RecursoInsuficienteException(String mensagem) { super(mensagem); }
}
