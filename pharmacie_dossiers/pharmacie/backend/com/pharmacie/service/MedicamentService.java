package com.pharmacie.service;

import com.pharmacie.model.*;
import java.util.List;

public interface MedicamentService {
    List<Medicament> rechercher(String nom, String forme);
    Medicament trouver(int id);
    void ajouter(Medicament m);
    void modifier(Medicament m);
    void supprimer(int id);
}
