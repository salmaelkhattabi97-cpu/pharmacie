package com.pharmacie.service.impl;

import com.pharmacie.dao.UtilisateurDao;
import com.pharmacie.exception.MetierException;
import com.pharmacie.model.Utilisateur;
import com.pharmacie.service.AuthService;

public class AuthServiceImpl implements AuthService {

    private final UtilisateurDao dao;

    public AuthServiceImpl(UtilisateurDao dao) {
        this.dao = dao;
    }

    @Override
    public Utilisateur connecter(String email, String motDePasse) {
        Validateur v = new Validateur();
        v.email("email", email);
        v.texte("motDePasse", motDePasse, 255);
        v.terminer();

        Utilisateur u = Sql.lire(() -> dao.findByLoginAndPassword(email.trim(), motDePasse));
        if (u == null) {
            throw new MetierException("Email ou mot de passe incorrect.");
        }
        return u;
    }
}
