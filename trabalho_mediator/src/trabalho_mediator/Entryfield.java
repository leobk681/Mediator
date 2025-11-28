package trabalho_mediator;

/*
 * EntryField é um campo de texto.
 * 
 * Quando o usuário altera o texto, chamamos SetText(),
 * que notifica o Mediator que o widget mudou.
 */
public class Entryfield extends widget {

    private String texto = "";

    public Entryfield(diretor dir) {
        super(dir);
    }

    // O usuário altera o texto
    public void setText(String novoTexto) {
        this.texto = novoTexto;
        System.out.println("EntryField: texto agora é: " + texto);

        alterado(); // notifica o Mediator
    }

    public String getText() {
        return texto;
    }
}
