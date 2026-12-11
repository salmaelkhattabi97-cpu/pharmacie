package com.pharmacie.web;

import com.pharmacie.exception.MetierException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends BaseServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        afficher("login", req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            Object utilisateur = app().getAuthService()
                    .connecter(req.getParameter("email"), req.getParameter("motDePasse"));
            req.getSession().setAttribute("utilisateur", utilisateur);
            req.changeSessionId();
            res.sendRedirect(req.getContextPath() + "/app/dashboard");
        } catch (MetierException e) {
            req.setAttribute("erreur", e.getMessage());
            afficher("login", req, res);
        }
    }
}
