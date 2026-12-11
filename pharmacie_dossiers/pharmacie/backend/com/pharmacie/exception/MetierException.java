package com.pharmacie.exception;

/** Règle métier non respectée : le message peut être affiché à l'utilisateur. */
public class MetierException extends RuntimeException {
    public MetierException(String message) {
        super(message);
    }
}
