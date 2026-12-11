package com.pharmacie.dao;

import com.pharmacie.model.*;
import java.sql.SQLException;
import java.util.List;

public interface UtilisateurDao {
    Utilisateur findById(int id) throws SQLException;
    Utilisateur findByLoginAndPassword(String login, String motDePasse) throws SQLException;
    List<Utilisateur> findAll() throws SQLException;
    void insert(Utilisateur u) throws SQLException;
    void update(Utilisateur u) throws SQLException;
    void delete(int id) throws SQLException;
}
