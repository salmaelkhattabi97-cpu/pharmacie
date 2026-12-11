package com.pharmacie.model;

import java.math.BigDecimal;
import java.util.List;

public class Dashboard {

    private final int nbMedicaments;
    private final int nbPerimes;
    private final int nbVentes;
    private final BigDecimal chiffreAffaires;
    private final List<Vente> dernieresVentes;

    public Dashboard(int nbMedicaments, int nbPerimes, int nbVentes,
                     BigDecimal chiffreAffaires, List<Vente> dernieresVentes) {
        this.nbMedicaments = nbMedicaments;
        this.nbPerimes = nbPerimes;
        this.nbVentes = nbVentes;
        this.chiffreAffaires = chiffreAffaires;
        this.dernieresVentes = dernieresVentes;
    }

    public int getNbMedicaments() { return nbMedicaments; }
    public int getNbPerimes() { return nbPerimes; }
    public int getNbVentes() { return nbVentes; }
    public BigDecimal getChiffreAffaires() { return chiffreAffaires; }
    public List<Vente> getDernieresVentes() { return dernieresVentes; }
}
