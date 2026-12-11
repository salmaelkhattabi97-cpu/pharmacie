package com.pharmacie.dao;

import com.pharmacie.model.*;
import java.sql.SQLException;
import java.util.List;

public interface DashboardDao {
    Dashboard charger() throws SQLException;
}
