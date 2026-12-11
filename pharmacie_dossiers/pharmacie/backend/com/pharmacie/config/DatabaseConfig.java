package com.pharmacie.config;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class DatabaseConfig {

    public static DataSource getDataSource() {
        try {
            return (DataSource) new InitialContext().lookup("java:comp/env/jdbc/pharmacie");
        } catch (NamingException e) {
            throw new IllegalStateException("DataSource introuvable", e);
        }
    }
}
