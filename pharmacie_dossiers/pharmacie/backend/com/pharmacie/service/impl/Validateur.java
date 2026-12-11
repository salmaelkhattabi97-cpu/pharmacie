package com.pharmacie.service.impl;

import com.pharmacie.exception.ValidationException;

import java.util.LinkedHashMap;
import java.util.Map;

final class Validateur {

    private final Map<String, String> erreurs = new LinkedHashMap<>();

    void texte(String champ, String valeur, int max) {
        if (valeur == null || valeur.isBlank()) {
            erreurs.put(champ, "Ce champ est obligatoire.");
        } else if (valeur.length() > max) {
            erreurs.put(champ, "Maximum " + max + " caractères.");
        }
    }

    void email(String champ, String valeur) {
        texte(champ, valeur, 150);
        verifier(champ, valeur != null && valeur.trim().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+"), "Email invalide.");
    }

    void verifier(String champ, boolean condition, String message) {
        if (!condition) {
            erreurs.putIfAbsent(champ, message);
        }
    }

    void terminer() {
        if (!erreurs.isEmpty()) {
            throw new ValidationException(erreurs);
        }
    }
}
