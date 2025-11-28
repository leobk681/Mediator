package trabalho_mediator;

import java.util.Scanner;

/*
 * Este é o Mediator concreto.
 * 
 * Ele conhece e controla os widgets.
 * 
 * Quando algum widget é alterado, é aqui que decidimos
 * o que acontece com os outros componentes.
 */
public class fonteDiretor extends diretor {

    private Entryfield entryField;
    private ListBox listBox;

    public Entryfield getEntryField() {
        return entryField;
    }

    @Override
    public void criarConexao() {

        // Cria e registra os widgets no Mediator
        listBox = new ListBox(this);
        entryField = new Entryfield(this);
    }

    @Override
    public void alteracaoWidget(widget w) {

        System.out.println("\nMediator: mudança detectada em " + w.getClass().getSimpleName());

        if (w instanceof Entryfield) {
            System.out.println("Mediator: EntryField mudou → atualizando ListBox...");
            listBox.getSelection();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        fonteDiretor d = new fonteDiretor();
        d.criarConexao();

        System.out.println("Digite algo no campo de texto (EntryField): ");
        String entrada = sc.nextLine();

        // O usuário realmente preenche o campo
        d.getEntryField().setText(entrada);

        sc.close();
    }

}
