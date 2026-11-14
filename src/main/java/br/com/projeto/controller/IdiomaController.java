package br.com.projeto.controller;

import br.com.projeto.i18n.I18n;
import br.com.projeto.i18n.Idioma;
import javafx.application.Platform;
import javafx.scene.control.ComboBox;

/** Liga um seletor de idioma à troca do idioma da aplicação. */
public final class IdiomaController {

    private IdiomaController() {
    }

    /**
     * Quando o usuário escolhe outro idioma, o idioma é trocado e salvo, e a tela é montada de novo
     * (é o que o Runnable informado deve fazer), para todos os textos aparecerem traduzidos.
     */
    public static void ligar(ComboBox<Idioma> seletor, Runnable recarregarTela) {
        seletor.setOnAction(e -> {
            Idioma escolhido = seletor.getValue();
            if (escolhido != null && escolhido != I18n.getAtual()) {
                I18n.definir(escolhido);
                // sai do evento do ComboBox antes de trocar a tela
                Platform.runLater(recarregarTela);
            }
        });
    }
}
