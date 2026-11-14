package br.com.projeto.i18n;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.ResourceBundle;
import java.util.Set;
import java.util.TreeSet;
import org.junit.jupiter.api.Test;

class I18nTest {

    private static ResourceBundle carregar(Idioma idioma) {
        return ResourceBundle.getBundle("i18n.messages", idioma.getLocale(),
                ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_PROPERTIES));
    }

    @Test
    void todosOsIdiomasTemAsMesmasChaves() {
        Set<String> esperadas = new TreeSet<>(carregar(Idioma.PORTUGUES).keySet());
        for (Idioma idioma : Idioma.values()) {
            assertEquals(esperadas, new TreeSet<>(carregar(idioma).keySet()), "Chaves diferentes em " + idioma);
        }
    }

    @Test
    void nenhumTextoFicaVazio() {
        for (Idioma idioma : Idioma.values()) {
            ResourceBundle pacote = carregar(idioma);
            for (String chave : pacote.keySet()) {
                assertFalse(pacote.getString(chave).isBlank(), "Texto vazio em " + idioma + ": " + chave);
            }
        }
    }

    @Test
    void traduzParaCadaIdioma() {
        I18n.usar(Idioma.PORTUGUES);
        assertEquals("Entrar", I18n.t("login.entrar"));
        I18n.usar(Idioma.INGLES);
        assertEquals("Sign in", I18n.t("login.entrar"));
        I18n.usar(Idioma.FRANCES);
        assertEquals("Se connecter", I18n.t("login.entrar"));
        I18n.usar(Idioma.ESPANHOL);
        assertEquals("Iniciar sesión", I18n.t("login.entrar"));
    }

    @Test
    void substituiOsArgumentos() {
        I18n.usar(Idioma.INGLES);
        assertEquals("The password must be at least 8 characters long.", I18n.t("erro.senhaCurta", 8));
    }

    @Test
    void chaveInexistenteDevolveAPropriaChave() {
        I18n.usar(Idioma.PORTUGUES);
        assertEquals("chave.que.nao.existe", I18n.t("chave.que.nao.existe"));
    }

    @Test
    void codigoDesconhecidoUsaOIdiomaPadrao() {
        assertEquals(Idioma.PORTUGUES, Idioma.doCodigo("xx", Idioma.PORTUGUES));
        assertEquals(Idioma.FRANCES, Idioma.doCodigo("FR", Idioma.PORTUGUES));
        assertEquals(4, Idioma.values().length);
    }
}
