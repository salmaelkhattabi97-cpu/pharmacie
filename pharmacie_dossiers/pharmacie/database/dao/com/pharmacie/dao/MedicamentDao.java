package com.pharmacie.dao;

import com.pharmacie.model.*;
import java.sql.SQLException;
import java.util.List;

public interface MedicamentDao {
    List<Medicament> findAll() throws SQLException;
    Medicament findById(int id) throws SQLException;
    List<Medicament> searchAndFilter(String nom, String forme) throws SQLException;
    void insert(Medicament m) throws SQLException;
    void update(Medicament m) throws SQLException;
    void delete(int id) throws SQLException;
}
