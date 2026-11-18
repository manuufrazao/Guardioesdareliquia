package dominio;
/** Excecao para acao que nao pode ser executada. */
public class AcaoInvalidaException extends IllegalStateException {
    public AcaoInvalidaException(String mensagem) { super(mensagem); }
}