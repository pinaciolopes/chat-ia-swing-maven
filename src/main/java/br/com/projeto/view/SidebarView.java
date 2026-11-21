package br.com.projeto.view;

import br.com.projeto.i18n.I18n;
import br.com.projeto.model.Conversa;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/** Barra lateral: nova conversa, lista de conversas, usuário, idioma, tema e logout. */
public class SidebarView extends VBox {

    private final Button botaoNova = new Button(I18n.t("sidebar.novaConversa"));
    private final ListView<Conversa> lista = new ListView<>();
    private final Label rotuloUsuario = new Label();
    private final SeletorIdioma seletorIdioma = new SeletorIdioma();
    private final Button botaoTema = new Button(I18n.t("sidebar.temaEscuro"));
    private final Button botaoSair = new Button(I18n.t("sidebar.sair"));

    public SidebarView() {
        getStyleClass().add("sidebar");
        setSpacing(10);
        setPadding(new Insets(14));
        setPrefWidth(260);
        setMinWidth(220);
        setMaxWidth(300);

        botaoNova.getStyleClass().add("botao-primario");
        botaoNova.setMaxWidth(Double.MAX_VALUE);

        Label titulo = new Label(I18n.t("sidebar.titulo"));
        titulo.getStyleClass().add("rotulo-sidebar");

        lista.getStyleClass().add("lista-conversas");
        lista.setPlaceholder(new Label(I18n.t("sidebar.vazio")));
        lista.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Conversa conversa, boolean vazio) {
                super.updateItem(conversa, vazio);
                setText(vazio || conversa == null ? null : conversa.getTitle());
            }
        });
        VBox.setVgrow(lista, Priority.ALWAYS);

        rotuloUsuario.getStyleClass().add("usuario-rodape");
        rotuloUsuario.setMaxWidth(Double.MAX_VALUE);

        Label rotuloIdioma = new Label(I18n.t("sidebar.idioma"));
        rotuloIdioma.getStyleClass().add("rotulo-sidebar");
        seletorIdioma.setMaxWidth(Double.MAX_VALUE);
        HBox linhaIdioma = new HBox(8, rotuloIdioma, seletorIdioma);
        linhaIdioma.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(seletorIdioma, Priority.ALWAYS);

        botaoTema.getStyleClass().add("botao-secundario");
        botaoTema.setMaxWidth(Double.MAX_VALUE);
        botaoSair.getStyleClass().add("botao-secundario");

        HBox acoes = new HBox(8, botaoTema, botaoSair);
        HBox.setHgrow(botaoTema, Priority.ALWAYS);

        getChildren().addAll(botaoNova, titulo, lista, rotuloUsuario, linhaIdioma, acoes);
    }

    public void definirUsuario(String nome) {
        rotuloUsuario.setText(nome);
    }

    /** Bloqueia a troca de conversa e de idioma enquanto a IA responde, para a resposta não se perder. */
    public void definirNavegacaoHabilitada(boolean habilitada) {
        botaoNova.setDisable(!habilitada);
        lista.setDisable(!habilitada);
        seletorIdioma.setDisable(!habilitada);
    }

    public Button getBotaoNova() { return botaoNova; }
    public ListView<Conversa> getLista() { return lista; }
    public SeletorIdioma getSeletorIdioma() { return seletorIdioma; }
    public Button getBotaoTema() { return botaoTema; }
    public Button getBotaoSair() { return botaoSair; }
}
