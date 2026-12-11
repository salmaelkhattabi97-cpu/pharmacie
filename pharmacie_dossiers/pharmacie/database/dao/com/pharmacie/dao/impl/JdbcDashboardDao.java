package com.pharmacie.dao.impl;

import com.pharmacie.dao.DashboardDao;
import com.pharmacie.model.Dashboard;
import com.pharmacie.model.Vente;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcDashboardDao implements DashboardDao {

    private final DataSource dataSource;

    public JdbcDashboardDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Dashboard charger() throws SQLException {
        String totaux = "SELECT (SELECT COUNT(*) FROM medicament), "
                + "(SELECT COUNT(*) FROM medicament WHERE date_expiration < CURDATE()), "
                + "COUNT(*), COALESCE(SUM(montant_total), 0) FROM vente WHERE statut = 'VALIDEE'";
        String recentes = "SELECT id_vente, date_vente, montant_total, id_utilisateur "
                + "FROM vente ORDER BY date_vente DESC LIMIT 5";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement psTotaux = conn.prepareStatement(totaux);
             PreparedStatement psRecentes = conn.prepareStatement(recentes);
             ResultSet rsTotaux = psTotaux.executeQuery();
             ResultSet rs = psRecentes.executeQuery()) {

            List<Vente> ventes = new ArrayList<>();
            while (rs.next()) {
                Vente v = new Vente();
                v.setId(rs.getInt("id_vente"));
                v.setDateVente(rs.getTimestamp("date_vente").toLocalDateTime());
                v.setMontantTotal(rs.getBigDecimal("montant_total"));
                v.setIdUtilisateur(rs.getInt("id_utilisateur"));
                ventes.add(v);
            }
            rsTotaux.next();
            return new Dashboard(rsTotaux.getInt(1), rsTotaux.getInt(2), rsTotaux.getInt(3),
                    rsTotaux.getBigDecimal(4), ventes);
        }
    }
}
