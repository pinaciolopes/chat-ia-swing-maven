package br.com.projeto.util;

import br.com.projeto.i18n.I18n;
import com.mongodb.MongoException;

/** Converte qualquer erro em uma mensagem compreensível, no idioma atual da aplicação. */
public final class ErrorHandler {

    private ErrorHandler() {
    }

    public static String paraUsuario(Throwable erro) {
        if (erro instanceof AppException) {
            return erro.getMessage();
        }

        // erro técnico: fica no console para o desenvolvedor, nunca na tela do usuário
        erro.printStackTrace();

        if (erro instanceof MongoException) {
            return I18n.t("erro.banco");
        }
        return I18n.t("erro.inesperado");
    }
}
