package br.com.projeto.util;

import br.com.projeto.i18n.I18n;

/**
 * Erro com mensagem amigável. O primeiro parâmetro é a chave do texto nos arquivos de idioma
 * (por exemplo "erro.credenciais"); a tradução é feita ao pedir a mensagem, no idioma atual.
 */
public class AppException extends RuntimeException {

    private final String chave;
    private final Object[] argumentos;

    /** Os argumentos substituem {0}, {1}... no texto (por exemplo: new AppException("erro.senhaCurta", 8)). */
    public AppException(String chave, Object... argumentos) {
        super(chave);
        this.chave = chave;
        this.argumentos = argumentos;
    }

    public AppException(String chave, Throwable causa) {
        super(chave, causa);
        this.chave = chave;
        this.argumentos = new Object[0];
    }

    @Override
    public String getMessage() {
        return I18n.t(chave, argumentos);
    }
}