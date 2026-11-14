package br.com.projeto.i18n;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.prefs.Preferences;

/** Textos da aplicação em vários idiomas. Uso: I18n.t("login.entrar") ou I18n.t("erro.senhaCurta", 8). */
public final class I18n {

    private static final String BASE = "i18n.messages";
    private static final String CHAVE_PREFERENCIA = "idioma";
    private static final Preferences PREFERENCIAS = Preferences.userNodeForPackage(I18n.class);

    private static Idioma atual = Idioma.PORTUGUES;
    private static ResourceBundle pacote;

    private I18n() {
    }

    /** Carrega o idioma salvo; na primeira execução, usa o idioma do Windows (se for suportado) ou o português. */
    public static synchronized void iniciar() {
        String salvo = PREFERENCIAS.get(CHAVE_PREFERENCIA, null);
        Idioma idioma = salvo != null
                ? Idioma.doCodigo(salvo, Idioma.PORTUGUES)
                : Idioma.doCodigo(Locale.getDefault().getLanguage(), Idioma.PORTUGUES);
        usar(idioma);
    }

    /** Troca o idioma e lembra a escolha neste computador. */
    public static synchronized void definir(Idioma idioma) {
        usar(idioma);
        PREFERENCIAS.put(CHAVE_PREFERENCIA, idioma.getCodigo());
    }

    /** Troca o idioma sem salvar (usado nos testes). */
    static synchronized void usar(Idioma idioma) {
        atual = idioma;
        pacote = ResourceBundle.getBundle(BASE, idioma.getLocale(),
                ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_PROPERTIES));
    }

    public static synchronized Idioma getAtual() {
        return atual;
    }

    /** Devolve o texto da chave no idioma atual, trocando {0}, {1}... pelos argumentos. */
    public static synchronized String t(String chave, Object... argumentos) {
        if (pacote == null) {
            iniciar();
        }
        String texto = pacote.containsKey(chave) ? pacote.getString(chave) : chave;
        for (int i = 0; i < argumentos.length; i++) {
            texto = texto.replace("{" + i + "}", String.valueOf(argumentos[i]));
        }
        return texto;
    }
}
