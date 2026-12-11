package com.pharmacie.service.impl;

import com.pharmacie.dao.FournisseurDao;
import com.pharmacie.dao.MedicamentDao;
import com.pharmacie.exception.MetierException;
import com.pharmacie.model.Medicament;
import com.pharmacie.service.MedicamentService;

import java.util.List;

public class MedicamentServiceImpl implements MedicamentService {

    private static final String CODE_PRIS = "Ce code-barres existe déjà.";

    private final MedicamentDao dao;
    private final FournisseurDao fournisseurDao;

    public MedicamentServiceImpl(MedicamentDao dao, FournisseurDao fournisseurDao) {
        this.dao = dao;
        this.fournisseurDao = fournisseurDao;
    }

    @Override
    public List<Medicament> rechercher(String nom, String forme) {
        return Sql.lire(() -> dao.searchAndFilter(nom, forme));
    }

    @Override
    public Medicament trouver(int id) {
        Medicament m = Sql.lire(() -> dao.findById(id));
        if (m == null) {
            throw new MetierException("Médicament introuvable.");
        }
        return m;
    }

    @Override
    public void ajouter(Medicament m) {
        valider(m);
        Sql.ecrire(() -> dao.insert(m), CODE_PRIS);
    }

    @Override
    public void modifier(Medicament m) {
        valider(m);
        Sql.ecrire(() -> dao.update(m), CODE_PRIS);
    }

    @Override
    public void supprimer(int id) {
        Sql.ecrire(() -> dao.delete(id),
                "Impossible de supprimer : ce médicament figure dans des ventes.");
    }

    private void valider(Medicament m) {
        Validateur v = new Validateur();
        v.texte("codeBarre", m.getCodeBarre(), 50);
        v.texte("nom", m.getNom(), 150);
        v.texte("forme", m.getForme(), 60);
        v.texte("dosage", m.getDosage(), 60);
        v.verifier("prixUnitaire", m.getPrixUnitaire() != null && m.getPrixUnitaire().signum() > 0,
                "Le prix doit être positif.");
        v.verifier("stockActuel", m.getStockActuel() >= 0, "Le stock ne peut pas être négatif.");
        v.verifier("dateExpiration", m.getDateExpiration() != null, "Date obligatoire.");
        v.verifier("idFournisseur", Sql.lire(() -> fournisseurDao.findById(m.getIdFournisseur())) != null,
                "Choisissez un fournisseur.");
        v.terminer();
    }
}
