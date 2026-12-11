package com.pharmacie.service.impl;

import com.pharmacie.exception.MetierException;
import com.pharmacie.exception.TechniqueException;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

/** Traduit les SQLException pour que la couche web ne les voie jamais. */
final class Sql {

    interface Requete<T> {
        T executer() throws SQLException;
    }

    interface Ecriture {
        void executer() throws SQLException;
    }

    private Sql() {
    }

    static <T> T lire(Requete<T> requete) {
        try {
            return requete.executer();
        } catch (SQLException e) {
            throw new TechniqueException(e);
        }
    }

    static void ecrire(Ecriture ecriture, String messageContrainte) {
        try {
            ecriture.executer();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new MetierException(messageContrainte);
        } catch (SQLException e) {
            throw new TechniqueException(e);
        }
    }
}
