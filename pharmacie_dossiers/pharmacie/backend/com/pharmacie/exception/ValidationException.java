package com.pharmacie.exception;

import java.util.Map;

/** Formulaire invalide : une erreur par champ. */
public class ValidationException extends MetierException {

    private final Map<String, String> erreurs;

    public ValidationException(Map<String, String> erreurs) {
        super("Veuillez corriger les champs du formulaire.");
        this.erreurs = erreurs;
    }

    public Map<String, String> getErreurs() {
        return erreurs;
    }
}
