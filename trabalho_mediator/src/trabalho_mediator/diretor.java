package trabalho_mediator;

/*
 * O "diretor" (ou Mediator) define a interface usada pelos widgets
 * para notificar que algo mudou.
 * 
 * Cada widget chama o método `alteracaoWidget(this)`
 * sempre que sofre alguma alteração.
 */
public abstract class diretor {

    // Método que cria a conexão entre os widgets
    public abstract void criarConexao();

    // Método chamado por qualquer widget que sofre alteração
    public abstract void alteracaoWidget(widget w);
}
