package com.pharmacie.dao;

import com.pharmacie.model.*;
import java.sql.SQLException;
import java.util.List;

public interface FournisseurDao {
    List<Fournisseur> findAll() throws SQLException;
    Fournisseur findById(int id) throws SQLException;
    void insert(Fournisseur f) throws SQLException;
    void update(Fournisseur f) throws SQLException;
    void delete(int id) throws SQLException;
}
