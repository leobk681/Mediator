package trabalho_mediator;

/*
 * A classe widget representa qualquer componente gráfico
 * (ListBox, EntryField, Botão, etc).
 * 
 * Cada widget possui uma referência ao Mediator (diretor).
 * 
 * Quando o widget muda, ele chama this.dir.alteracaoWidget(this)
 * para avisar o Mediator.
 */
public abstract class widget {

    protected diretor dir;

    public widget(diretor dir) {
        this.dir = dir;
    }

    // Método que o widget chama quando é alterado
    public void alterado() {
        dir.alteracaoWidget(this);
    }
}
