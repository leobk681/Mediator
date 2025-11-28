package trabalho_mediator;

/*
 * A ListBox é um widget que poderia ter uma lista de itens.
 * Para simplificar, quando ela é consultada, só imprime uma mensagem.
 */
public class ListBox extends widget {

    public ListBox(diretor dir) {
        super(dir);
    }

    // Simulação de recuperar o item selecionado
    public void getSelection() {
        System.out.println("ListBox: recuperou pipi e popo");
    }
}
