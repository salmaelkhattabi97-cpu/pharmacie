package com.pharmacie.service.impl;

import com.pharmacie.dao.FournisseurDao;
import com.pharmacie.exception.MetierException;
import com.pharmacie.model.Fournisseur;
import com.pharmacie.service.FournisseurService;

import java.util.List;

public class FournisseurServiceImpl implements FournisseurService {

    private static final String NOM_PRIS = "Un fournisseur porte déjà ce nom.";

    private final FournisseurDao dao;

    public FournisseurServiceImpl(FournisseurDao dao) {
        this.dao = dao;
    }

    @Override
    public List<Fournisseur> lister() {
        return Sql.lire(dao::findAll);
    }

    @Override
    public Fournisseur trouver(int id) {
        Fournisseur f = Sql.lire(() -> dao.findById(id));
        if (f == null) {
            throw new MetierException("Fournisseur introuvable.");
        }
        return f;
    }

    @Override
    public void ajouter(Fournisseur f) {
        valider(f);
        Sql.ecrire(() -> dao.insert(f), NOM_PRIS);
    }

    @Override
    public void modifier(Fournisseur f) {
        valider(f);
        Sql.ecrire(() -> dao.update(f), NOM_PRIS);
    }

    @Override
    public void supprimer(int id) {
        Sql.ecrire(() -> dao.delete(id),
                "Impossible de supprimer : des médicaments sont liés à ce fournisseur.");
    }

    private void valider(Fournisseur f) {
        Validateur v = new Validateur();
        v.texte("nom", f.getNom(), 120);
        v.texte("telephone", f.getTelephone(), 30);
        v.verifier("telephone", f.getTelephone() != null && f.getTelephone().matches("\\+?[0-9 ]{10,17}"),
                "Numéro de téléphone invalide.");
        v.email("email", f.getEmail());
        v.texte("adresse", f.getAdresse(), 255);
        v.terminer();
    }
}
