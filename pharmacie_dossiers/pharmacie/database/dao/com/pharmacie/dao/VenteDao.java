package com.pharmacie.dao;

import com.pharmacie.model.*;
import java.sql.SQLException;
import java.util.List;

public interface VenteDao {
    void enregistrerVente(Vente vente) throws SQLException;
    List<Vente> findAll() throws SQLException;
    List<LigneVente> findLignesByVenteId(int idVente) throws SQLException;
}
