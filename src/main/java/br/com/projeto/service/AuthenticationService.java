package br.com.projeto.service;

import br.com.projeto.model.Usuario;
import br.com.projeto.repository.UsuarioRepository;
import br.com.projeto.util.AppException;
import com.mongodb.MongoWriteException;
import java.time.Instant;
import java.util.regex.Pattern;
import org.mindrot.jbcrypt.BCrypt;

public class AuthenticationService {

    public static final int TAMANHO_MINIMO_SENHA = 8;
    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    private final UsuarioRepository usuarioRepository = new UsuarioRepository();

    public Usuario cadastrar(String nome, String email, String senha, String confirmacao) {
        if (vazio(nome) || vazio(email) || vazio(senha) || vazio(confirmacao)) {
            throw new AppException("erro.preenchaCampos");
        }

        String emailNormalizado = email.trim().toLowerCase();
        if (!EMAIL.matcher(emailNormalizado).matches()) {
            throw new AppException("erro.emailInvalido");
        }

        validarSenha(senha);

        if (!senha.equals(confirmacao)) {
            throw new AppException("erro.confirmacao");
        }

        if (usuarioRepository.buscarPorEmail(emailNormalizado).isPresent()) {
            throw new AppException("erro.emailDuplicado");
        }

        Usuario usuario = new Usuario();
        usuario.setName(nome.trim());
        usuario.setEmail(emailNormalizado);
        usuario.setPasswordHash(BCrypt.hashpw(senha, BCrypt.gensalt(12)));
        usuario.setCreatedAt(Instant.now());

        try {
            return usuarioRepository.inserir(usuario);
        } catch (MongoWriteException e) {
            throw new AppException("erro.emailDuplicado", e);
        }
    }

    public Usuario login(String email, String senha) {
        if (vazio(email) || senha == null || senha.isEmpty()) {
            throw new AppException("erro.informeEmailSenha");
        }

        Usuario usuario = usuarioRepository.buscarPorEmail(email.trim().toLowerCase())
                .orElseThrow(() -> new AppException("erro.credenciais"));

        if (!BCrypt.checkpw(senha, usuario.getPasswordHash())) {
            throw new AppException("erro.credenciais");
        }

        SessionManagerService.getInstance().iniciar(usuario);
        return usuario;
    }

    public void logout() {
        SessionManagerService.getInstance().encerrar();
    }

    public static void validarSenha(String senha) {
        if (senha == null || senha.length() < TAMANHO_MINIMO_SENHA) {
            throw new AppException("erro.senhaCurta", TAMANHO_MINIMO_SENHA);
        }
    }

    private static boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }
}