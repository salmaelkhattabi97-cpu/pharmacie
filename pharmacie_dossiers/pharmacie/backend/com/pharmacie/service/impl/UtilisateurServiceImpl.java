package com.pharmacie.service.impl;

import com.pharmacie.dao.UtilisateurDao;
import com.pharmacie.exception.MetierException;
import com.pharmacie.model.Utilisateur;
import com.pharmacie.service.UtilisateurService;

import java.util.List;

public class UtilisateurServiceImpl implements UtilisateurService {

    private static final String EMAIL_PRIS = "Cet email est déjà utilisé.";

    private final UtilisateurDao dao;

    public UtilisateurServiceImpl(UtilisateurDao dao) {
        this.dao = dao;
    }

    @Override
    public List<Utilisateur> lister() {
        return Sql.lire(dao::findAll);
    }

    @Override
    public Utilisateur trouver(int id) {
        Utilisateur u = Sql.lire(() -> dao.findById(id));
        if (u == null) {
            throw new MetierException("Utilisateur introuvable.");
        }
        return u;
    }

    @Override
    public void ajouter(Utilisateur u) {
        valider(u);
        Sql.ecrire(() -> dao.insert(u), EMAIL_PRIS);
    }

    @Override
    public void modifier(Utilisateur u) {
        Utilisateur ancien = trouver(u.getId());
        if (u.getMotDePasse() == null || u.getMotDePasse().isBlank()) {
            u.setMotDePasse(ancien.getMotDePasse());
        }
        valider(u);
        Sql.ecrire(() -> dao.update(u), EMAIL_PRIS);
    }

    @Override
    public void supprimer(int id, int idUtilisateurConnecte) {
        if (id == idUtilisateurConnecte) {
            throw new MetierException("Vous ne pouvez pas supprimer votre propre compte.");
        }
        Sql.ecrire(() -> dao.delete(id),
                "Cet utilisateur a des ventes : désactivez-le au lieu de le supprimer.");
    }

    private void valider(Utilisateur u) {
        Validateur v = new Validateur();
        v.texte("nom", u.getNom(), 100);
        v.email("email", u.getEmail());
        v.texte("motDePasse", u.getMotDePasse(), 255);
        v.verifier("motDePasse", u.getMotDePasse() != null && u.getMotDePasse().length() >= 6,
                "Au moins 6 caractères.");
        v.verifier("role", "ADMIN".equals(u.getRole()) || "VENDEUR".equals(u.getRole()), "Rôle invalide.");
        v.terminer();
    }
}
