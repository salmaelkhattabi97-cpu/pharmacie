package com.pharmacie.service.impl;

import com.pharmacie.dao.DashboardDao;
import com.pharmacie.model.Dashboard;
import com.pharmacie.service.DashboardService;

public class DashboardServiceImpl implements DashboardService {

    private final DashboardDao dao;

    public DashboardServiceImpl(DashboardDao dao) {
        this.dao = dao;
    }

    @Override
    public Dashboard charger() {
        return Sql.lire(dao::charger);
    }
}
