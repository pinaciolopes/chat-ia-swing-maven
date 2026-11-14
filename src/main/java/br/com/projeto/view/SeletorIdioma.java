package br.com.projeto.view;

import br.com.projeto.i18n.I18n;
import br.com.projeto.i18n.Idioma;
import javafx.scene.control.ComboBox;

/** Lista suspensa com os idiomas disponíveis. Começa com o idioma atual da aplicação. */
public class SeletorIdioma extends ComboBox<Idioma> {

    public SeletorIdioma() {
        getItems().setAll(Idioma.values());
        setValue(I18n.getAtual());
        getStyleClass().add("seletor-idioma");
        setFocusTraversable(false);
    }
}
