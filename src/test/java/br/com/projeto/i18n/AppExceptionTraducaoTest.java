package br.com.projeto.i18n;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import br.com.projeto.util.AppException;
import org.junit.jupiter.api.Test;

class AppExceptionTraducaoTest {

    @Test
    void mensagemSegueOIdiomaAtual() {
        AppException erro = new AppException("erro.credenciais");

        I18n.usar(Idioma.PORTUGUES);
        assertEquals("E-mail ou senha inválidos.", erro.getMessage());
        I18n.usar(Idioma.INGLES);
        assertEquals("Invalid email or password.", erro.getMessage());
        I18n.usar(Idioma.FRANCES);
        assertEquals("E-mail ou mot de passe invalide.", erro.getMessage());
        I18n.usar(Idioma.ESPANHOL);
        assertEquals("Correo o contraseña no válidos.", erro.getMessage());
    }

    @Test
    void substituiOsArgumentos() {
        I18n.usar(Idioma.ESPANHOL);
        assertEquals("La contraseña debe tener al menos 8 caracteres.",
                new AppException("erro.senhaCurta", 8).getMessage());
    }

    @Test
    void textoSemChaveContinuaAparecendoComoEsta() {
        I18n.usar(Idioma.INGLES);
        assertEquals("Mensagem antiga", new AppException("Mensagem antiga").getMessage());
    }

    @Test
    void guardaACausa() {
        Throwable causa = new RuntimeException("falha original");
        assertSame(causa, new AppException("erro.banco", causa).getCause());
    }
}