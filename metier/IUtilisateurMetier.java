package metier;

import entities.Utilisateur;
import java.util.Optional;

public interface IUtilisateurMetier {
    Optional<Utilisateur> login(String email, String motDePasse);
}
