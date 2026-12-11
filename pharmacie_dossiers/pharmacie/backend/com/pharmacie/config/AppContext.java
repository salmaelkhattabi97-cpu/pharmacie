package com.pharmacie.config;

import com.pharmacie.dao.*;
import com.pharmacie.dao.impl.*;
import com.pharmacie.service.*;
import com.pharmacie.service.impl.*;

import javax.sql.DataSource;

/** Seul endroit qui crée et relie les objets de l'application. */
public class AppContext {

    private final AuthService authService;
    private final UtilisateurService utilisateurService;
    private final FournisseurService fournisseurService;
    private final MedicamentService medicamentService;
    private final VenteService venteService;
    private final DashboardService dashboardService;

    public AppContext(DataSource dataSource) {
        UtilisateurDao utilisateurDao = new JdbcUtilisateurDao(dataSource);
        FournisseurDao fournisseurDao = new JdbcFournisseurDao(dataSource);
        MedicamentDao medicamentDao = new JdbcMedicamentDao(dataSource);
        VenteDao venteDao = new JdbcVenteDao(dataSource);
        DashboardDao dashboardDao = new JdbcDashboardDao(dataSource);

        authService = new AuthServiceImpl(utilisateurDao);
        utilisateurService = new UtilisateurServiceImpl(utilisateurDao);
        fournisseurService = new FournisseurServiceImpl(fournisseurDao);
        medicamentService = new MedicamentServiceImpl(medicamentDao, fournisseurDao);
        venteService = new VenteServiceImpl(venteDao, medicamentDao);
        dashboardService = new DashboardServiceImpl(dashboardDao);
    }

    public AuthService getAuthService() { return authService; }
    public UtilisateurService getUtilisateurService() { return utilisateurService; }
    public FournisseurService getFournisseurService() { return fournisseurService; }
    public MedicamentService getMedicamentService() { return medicamentService; }
    public VenteService getVenteService() { return venteService; }
    public DashboardService getDashboardService() { return dashboardService; }
}
