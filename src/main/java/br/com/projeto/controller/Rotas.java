package br.com.projeto.controller;

import br.com.projeto.i18n.I18n;
import br.com.projeto.view.CadastroView;
import br.com.projeto.view.ChatView;
import br.com.projeto.view.LoginView;
import br.com.projeto.view.Navegador;
import br.com.projeto.view.RecuperarSenhaView;
import org.bson.types.ObjectId;

/** Um método por tela: monta a View, liga o Controller e exibe. */
public final class Rotas {

    private Rotas() {
    }

    public static void irParaLogin() {
        LoginView view = new LoginView();
        new LoginController(view);
        Navegador.mostrar(view, I18n.t("titulo.login"));
    }

    public static void irParaCadastro() {
        CadastroView view = new CadastroView();
        new CadastroController(view);
        Navegador.mostrar(view, I18n.t("titulo.cadastro"));
    }

    public static void irParaRecuperarSenha() {
        RecuperarSenhaView view = new RecuperarSenhaView();
        new RecuperarSenhaController(view);
        Navegador.mostrar(view, I18n.t("titulo.recuperar"));
    }

    public static void irParaChat() {
        irParaChat(null);
    }

    /** Abre o chat já com a conversa informada selecionada (usado ao trocar de idioma). */
    public static void irParaChat(ObjectId conversaInicial) {
        ChatView view = new ChatView();
        new ChatController(view, conversaInicial);
        Navegador.mostrar(view, I18n.t("titulo.chat"));
    }
}
