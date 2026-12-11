package com.pharmacie.dao.impl;

import com.pharmacie.dao.MedicamentDao;
import com.pharmacie.model.Medicament;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcMedicamentDao implements MedicamentDao {

    private final DataSource dataSource;

    public JdbcMedicamentDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public List<Medicament> findAll() throws SQLException {
        String sql = "SELECT id_medicament, code_barre, nom, forme, dosage, prix_unitaire, stock_actuel, date_expiration, id_fournisseur " +
                     "FROM medicament ORDER BY nom ASC";
        List<Medicament> list = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public Medicament findById(int id) throws SQLException {
        String sql = "SELECT id_medicament, code_barre, nom, forme, dosage, prix_unitaire, stock_actuel, date_expiration, id_fournisseur " +
                     "FROM medicament WHERE id_medicament = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Medicament> searchAndFilter(String nomRecherche, String formeFiltre) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT id_medicament, code_barre, nom, forme, dosage, prix_unitaire, stock_actuel, date_expiration, id_fournisseur " +
            "FROM medicament WHERE 1=1"
        );
        List<Object> params = new ArrayList<>();

        if (nomRecherche != null && !nomRecherche.trim().isEmpty()) {
            sql.append(" AND nom LIKE ?");
            params.add("%" + nomRecherche.trim() + "%");
        }
        if (formeFiltre != null && !formeFiltre.trim().isEmpty()) {
            sql.append(" AND forme = ?");
            params.add(formeFiltre.trim());
        }
        sql.append(" ORDER BY nom ASC");

        List<Medicament> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    @Override
    public void insert(Medicament m) throws SQLException {
        String sql = "INSERT INTO medicament (code_barre, nom, forme, dosage, prix_unitaire, stock_actuel, date_expiration, id_fournisseur) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, m.getCodeBarre());
            ps.setString(2, m.getNom());
            ps.setString(3, m.getForme());
            ps.setString(4, m.getDosage());
            ps.setBigDecimal(5, m.getPrixUnitaire());
            ps.setInt(6, m.getStockActuel());
            ps.setDate(7, m.getDateExpiration() != null ? Date.valueOf(m.getDateExpiration()) : null);
            ps.setInt(8, m.getIdFournisseur());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    m.setId(keys.getInt(1));
                }
            }
        }
    }

    @Override
    public void update(Medicament m) throws SQLException {
        String sql = "UPDATE medicament SET code_barre = ?, nom = ?, forme = ?, dosage = ?, prix_unitaire = ?, " +
                     "stock_actuel = ?, date_expiration = ?, id_fournisseur = ? WHERE id_medicament = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getCodeBarre());
            ps.setString(2, m.getNom());
            ps.setString(3, m.getForme());
            ps.setString(4, m.getDosage());
            ps.setBigDecimal(5, m.getPrixUnitaire());
            ps.setInt(6, m.getStockActuel());
            ps.setDate(7, m.getDateExpiration() != null ? Date.valueOf(m.getDateExpiration()) : null);
            ps.setInt(8, m.getIdFournisseur());
            ps.setInt(9, m.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM medicament WHERE id_medicament = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Medicament mapRow(ResultSet rs) throws SQLException {
        Medicament m = new Medicament();
        m.setId(rs.getInt("id_medicament"));
        m.setCodeBarre(rs.getString("code_barre"));
        m.setNom(rs.getString("nom"));
        m.setForme(rs.getString("forme"));
        m.setDosage(rs.getString("dosage"));
        m.setPrixUnitaire(rs.getBigDecimal("prix_unitaire"));
        m.setStockActuel(rs.getInt("stock_actuel"));
        Date exp = rs.getDate("date_expiration");
        if (exp != null) {
            m.setDateExpiration(exp.toLocalDate());
        }
        m.setIdFournisseur(rs.getInt("id_fournisseur"));
        return m;
    }
}