package com.pharmacie.dao.impl;

import com.pharmacie.dao.UtilisateurDao;
import com.pharmacie.model.Utilisateur;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcUtilisateurDao implements UtilisateurDao {

    private final DataSource dataSource;

    public JdbcUtilisateurDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Utilisateur findById(int id) throws SQLException {
        String sql = "SELECT id_utilisateur, nom, email, mot_de_passe, role, actif, date_creation FROM utilisateur WHERE id_utilisateur = ?";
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
    public Utilisateur findByLoginAndPassword(String login, String motDePasse) throws SQLException {
        String sql = "SELECT id_utilisateur, nom, email, mot_de_passe, role, actif, date_creation FROM utilisateur WHERE email = ? AND mot_de_passe = ? AND actif = TRUE";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, motDePasse);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Utilisateur> findAll() throws SQLException {
        String sql = "SELECT id_utilisateur, nom, email, mot_de_passe, role, actif, date_creation FROM utilisateur ORDER BY nom ASC";
        List<Utilisateur> list = new ArrayList<>();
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
    public void insert(Utilisateur u) throws SQLException {
        String sql = "INSERT INTO utilisateur (nom, email, mot_de_passe, role, actif) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getNom());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getMotDePasse());
            ps.setString(4, u.getRole());
            ps.setBoolean(5, u.isActif());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    u.setId(keys.getInt(1));
                }
            }
        }
    }

    @Override
    public void update(Utilisateur u) throws SQLException {
        String sql = "UPDATE utilisateur SET nom = ?, email = ?, mot_de_passe = ?, role = ?, actif = ? WHERE id_utilisateur = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getNom());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getMotDePasse());
            ps.setString(4, u.getRole());
            ps.setBoolean(5, u.isActif());
            ps.setInt(6, u.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM utilisateur WHERE id_utilisateur = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Utilisateur mapRow(ResultSet rs) throws SQLException {
        Utilisateur u = new Utilisateur();
        u.setId(rs.getInt("id_utilisateur"));
        u.setNom(rs.getString("nom"));
        u.setEmail(rs.getString("email"));
        u.setMotDePasse(rs.getString("mot_de_passe"));
        u.setRole(rs.getString("role"));
        u.setActif(rs.getBoolean("actif"));
        u.setDateCreation(rs.getTimestamp("date_creation"));
        return u;
    }
}
