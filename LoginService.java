package backend;

import java.util.Optional;

public class LoginService {
    private final String USER = "admin";
    private final String PASS = "1234";

    public boolean autenticar(String usuario, String contrasena) {
        Optional<String> userOpt = Optional.ofNullable(usuario);
        return userOpt.filter(u -> u.equals(USER))
                      .map(u -> contrasena.equals(PASS))
                      .orElse(false);
    }
}
