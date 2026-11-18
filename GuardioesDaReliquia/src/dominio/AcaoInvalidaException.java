package dominio;
/** Ação não permitida no estado atual. */
public class AcaoInvalidaException extends IllegalStateException {
    public AcaoInvalidaException(String mensagem) { super(mensagem); }
}
