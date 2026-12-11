package com.pharmacie.service;

import com.pharmacie.model.*;

public interface AuthService {
    Utilisateur connecter(String email, String motDePasse);
}
