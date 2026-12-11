package com.pharmacie.dao.impl;

import com.pharmacie.dao.VenteDao;
import com.pharmacie.model.LigneVente;
import com.pharmacie.model.Vente;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class JdbcVenteDao implements VenteDao {

    private final DataSource dataSource;

    public JdbcVenteDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void enregistrerVente(Vente vente) throws SQLException {
        String insertVenteSql = "INSERT INTO vente (date_vente, montant_total, id_utilisateur) VALUES (?, ?, ?)";
        String insertLigneSql = "INSERT INTO ligne_vente (id_vente, id_medicament, quantite, prix_unitaire) VALUES (?, ?, ?, ?)";
        String updateStockSql = "UPDATE medicament SET stock_actuel = stock_actuel - ? WHERE id_medicament = ? AND stock_actuel >= ?";

        try (Connection conn = dataSource.getConnection()) {
            conn.setAutoCommit(false);

            try {
                LocalDateTime dateVente = vente.getDateVente() != null ? vente.getDateVente() : LocalDateTime.now();

                try (PreparedStatement psVente = conn.prepareStatement(insertVenteSql, Statement.RETURN_GENERATED_KEYS)) {
                    psVente.setTimestamp(1, Timestamp.valueOf(dateVente));
                    psVente.setBigDecimal(2, vente.getMontantTotal());
                    psVente.setInt(3, vente.getIdUtilisateur());
                    psVente.executeUpdate();

                    try (ResultSet keys = psVente.getGeneratedKeys()) {
                        if (keys.next()) {
                            vente.setId(keys.getInt(1));
                        } else {
                            throw new SQLException("Echec de recuperation de l'identifiant de la vente.");
                        }
                    }
                }

                try (PreparedStatement psLigne = conn.prepareStatement(insertLigneSql);
                     PreparedStatement psStock = conn.prepareStatement(updateStockSql)) {

                    for (LigneVente ligne : vente.getLignes()) {
                        ligne.setIdVente(vente.getId());

                        psLigne.setInt(1, ligne.getIdVente());
                        psLigne.setInt(2, ligne.getIdMedicament());
                        psLigne.setInt(3, ligne.getQuantite());
                        psLigne.setBigDecimal(4, ligne.getPrixUnitaire());
                        psLigne.executeUpdate();

                        psStock.setInt(1, ligne.getQuantite());
                        psStock.setInt(2, ligne.getIdMedicament());
                        psStock.setInt(3, ligne.getQuantite());
                        int updatedRows = psStock.executeUpdate();

                        if (updatedRows == 0) {
                            throw new SQLException("Stock insuffisant pour le medicament ID: " + ligne.getIdMedicament());
                        }
                    }
                }

                conn.commit();
            } catch (SQLException e) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    @Override
    public List<Vente> findAll() throws SQLException {
        String sql = "SELECT id_vente, date_vente, montant_total, id_utilisateur FROM vente ORDER BY date_vente DESC";
        List<Vente> list = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Vente v = new Vente();
                v.setId(rs.getInt("id_vente"));
                Timestamp ts = rs.getTimestamp("date_vente");
                if (ts != null) {
                    v.setDateVente(ts.toLocalDateTime());
                }
                v.setMontantTotal(rs.getBigDecimal("montant_total"));
                v.setIdUtilisateur(rs.getInt("id_utilisateur"));
                list.add(v);
            }
        }
        return list;
    }

    @Override
    public List<LigneVente> findLignesByVenteId(int idVente) throws SQLException {
        String sql = "SELECT id_vente, id_medicament, quantite, prix_unitaire FROM ligne_vente WHERE id_vente = ?";
        List<LigneVente> list = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idVente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    LigneVente lv = new LigneVente();
                    lv.setIdVente(rs.getInt("id_vente"));
                    lv.setIdMedicament(rs.getInt("id_medicament"));
                    lv.setQuantite(rs.getInt("quantite"));
                    lv.setPrixUnitaire(rs.getBigDecimal("prix_unitaire"));
                    list.add(lv);
                }
            }
        }
        return list;
    }
}