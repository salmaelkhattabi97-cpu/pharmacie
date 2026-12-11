package com.pharmacie.service;

import com.pharmacie.model.*;
import java.util.List;
import java.util.Map;

public interface VenteService {
    Vente vendre(int idUtilisateur, Map<Integer, Integer> quantites);
    List<Vente> lister();
    List<LigneVente> lignes(int idVente);
}
