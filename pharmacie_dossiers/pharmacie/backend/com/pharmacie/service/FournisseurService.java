package com.pharmacie.service;

import com.pharmacie.model.*;
import java.util.List;

public interface FournisseurService {
    List<Fournisseur> lister();
    Fournisseur trouver(int id);
    void ajouter(Fournisseur f);
    void modifier(Fournisseur f);
    void supprimer(int id);
}
