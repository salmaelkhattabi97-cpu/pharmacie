package com.pharmacie.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/app/medicaments")
public class MedicamentServlet extends BaseServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setAttribute("medicaments", app().getMedicamentService()
                .rechercher(req.getParameter("nom"), req.getParameter("forme")));
        afficher("medicaments", req, res);
    }
}
