package com.pharmacie.service.impl;

import com.pharmacie.dao.MedicamentDao;
import com.pharmacie.dao.VenteDao;
import com.pharmacie.exception.MetierException;
import com.pharmacie.exception.TechniqueException;
import com.pharmacie.model.LigneVente;
import com.pharmacie.model.Medicament;
import com.pharmacie.model.Vente;
import com.pharmacie.service.VenteService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class VenteServiceImpl implements VenteService {

    private final VenteDao venteDao;
    private final MedicamentDao medicamentDao;

    public VenteServiceImpl(VenteDao venteDao, MedicamentDao medicamentDao) {
        this.venteDao = venteDao;
        this.medicamentDao = medicamentDao;
    }

    @Override
    public Vente vendre(int idUtilisateur, Map<Integer, Integer> quantites) {
        if (quantites == null || quantites.isEmpty()) {
            throw new MetierException("La vente doit contenir au moins un médicament.");
        }
        Vente vente = new Vente();
        vente.setIdUtilisateur(idUtilisateur);
        vente.setDateVente(LocalDateTime.now());
        BigDecimal total = BigDecimal.ZERO;

        for (Map.Entry<Integer, Integer> demande : quantites.entrySet()) {
            LigneVente ligne = creerLigne(demande.getKey(), demande.getValue());
            vente.getLignes().add(ligne);
            total = total.add(ligne.getPrixUnitaire().multiply(BigDecimal.valueOf(ligne.getQuantite())));
        }
        vente.setMontantTotal(total);

        try {
            venteDao.enregistrerVente(vente);
        } catch (SQLException e) {
            throw new TechniqueException(e);
        }
        return vente;
    }

    /** Applique les règles métier ; le prix vient de la base, jamais du formulaire. */
    private LigneVente creerLigne(int idMedicament, Integer quantite) {
        if (quantite == null || quantite <= 0) {
            throw new MetierException("La quantité doit être positive.");
        }
        Medicament m = Sql.lire(() -> medicamentDao.findById(idMedicament));
        if (m == null) {
            throw new MetierException("Médicament introuvable.");
        }
        if (m.getDateExpiration().isBefore(LocalDate.now())) {
            throw new MetierException("Vente refusée : « " + m.getNom() + " » est périmé.");
        }
        if (m.getStockActuel() < quantite) {
            throw new MetierException("Stock insuffisant pour « " + m.getNom()
                    + " » (disponible : " + m.getStockActuel() + ").");
        }
        LigneVente ligne = new LigneVente();
        ligne.setIdMedicament(idMedicament);
        ligne.setQuantite(quantite);
        ligne.setPrixUnitaire(m.getPrixUnitaire());
        return ligne;
    }

    @Override
    public List<Vente> lister() {
        return Sql.lire(venteDao::findAll);
    }

    @Override
    public List<LigneVente> lignes(int idVente) {
        return Sql.lire(() -> venteDao.findLignesByVenteId(idVente));
    }
}
