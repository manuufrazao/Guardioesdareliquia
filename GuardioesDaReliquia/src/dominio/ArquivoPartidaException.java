package dominio;
/** Excecao de leitura ou gravacao da partida. */
public class ArquivoPartidaException extends Exception {
    public ArquivoPartidaException(String mensagem, Throwable causa) { super(mensagem, causa); }
    public ArquivoPartidaException(String mensagem) { super(mensagem); }
}