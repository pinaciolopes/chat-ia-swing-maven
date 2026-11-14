package br.com.projeto.i18n;

import java.util.Locale;

/** Idiomas disponíveis na aplicação. O nome exibido fica no próprio idioma. */
public enum Idioma {
    PORTUGUES("pt", "Português"),
    INGLES("en", "English"),
    FRANCES("fr", "Français"),
    ESPANHOL("es", "Español");

    private final String codigo;
    private final String nomeExibido;

    Idioma(String codigo, String nomeExibido) {
        this.codigo = codigo;
        this.nomeExibido = nomeExibido;
    }

    public String getCodigo() {
        return codigo;
    }

    public Locale getLocale() {
        return Locale.forLanguageTag(codigo);
    }

    /** Devolve o idioma do código informado, ou o padrão se o código não existir. */
    public static Idioma doCodigo(String codigo, Idioma padrao) {
        for (Idioma idioma : values()) {
            if (idioma.codigo.equalsIgnoreCase(codigo)) {
                return idioma;
            }
        }
        return padrao;
    }

    /** Usado pelo ComboBox: mostra "Português", "English"... */
    @Override
    public String toString() {
        return nomeExibido;
    }
}
