package com.pharmacie.exception;

/** Erreur technique : à écrire dans les journaux, jamais à afficher. */
public class TechniqueException extends RuntimeException {
    public TechniqueException(Throwable cause) {
        super("Une erreur technique est survenue.", cause);
    }
}
