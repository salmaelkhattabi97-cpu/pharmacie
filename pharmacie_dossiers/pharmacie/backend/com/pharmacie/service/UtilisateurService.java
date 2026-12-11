package com.pharmacie.service;

import com.pharmacie.model.*;
import java.util.List;

public interface UtilisateurService {
    List<Utilisateur> lister();
    Utilisateur trouver(int id);
    void ajouter(Utilisateur u);
    void modifier(Utilisateur u);
    void supprimer(int id, int idUtilisateurConnecte);
}
