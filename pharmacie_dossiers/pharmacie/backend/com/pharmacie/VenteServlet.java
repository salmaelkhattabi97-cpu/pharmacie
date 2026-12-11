package com.pharmacie.web;

import com.pharmacie.model.Medicament;
import com.pharmacie.model.Utilisateur;
import com.pharmacie.model.Vente;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/app/ventes")
public class VenteServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        chargerPage(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        Utilisateur user = (Utilisateur) req.getSession()
                .getAttribute("utilisateur");

        Map<Integer, Integer> quantites = new HashMap<>();

        try {
            Enumeration<String> noms = req.getParameterNames();

            while (noms.hasMoreElements()) {
                String nom = noms.nextElement();

                if (nom.startsWith("qte_")) {
                    int idMedicament = Integer.parseInt(
                            nom.substring(4));

                    String valeur = req.getParameter(nom);

                    if (valeur != null && !valeur.trim().isEmpty()) {
                        int quantite = Integer.parseInt(valeur.trim());

                        if (quantite > 0) {
                            quantites.put(idMedicament, quantite);
                        }
                    }
                }
            }

            app().getVenteService().vendre(user.getId(), quantites);

            res.sendRedirect(req.getContextPath()
                    + "/app/ventes?success=1");

        } catch (NumberFormatException e) {
            req.setAttribute("erreur",
                    "Veuillez saisir des quantités valides.");
            chargerPage(req, res);

        } catch (RuntimeException e) {
            req.setAttribute("erreur", e.getMessage());
            chargerPage(req, res);
        }
    }

    private void chargerPage(HttpServletRequest req,
                             HttpServletResponse res)
            throws ServletException, IOException {

        Utilisateur user = (Utilisateur) req.getSession()
                .getAttribute("utilisateur");

        req.setAttribute("medicaments",
                app().getMedicamentService().rechercher(null, null));

        List<Vente> toutesLesVentes =
                app().getVenteService().lister();

        List<Vente> ventes = new ArrayList<>();

        if ("ADMIN".equals(user.getRole())) {
            ventes = toutesLesVentes;
        } else {
            for (Vente vente : toutesLesVentes) {
                if (vente.getIdUtilisateur() == user.getId()) {
                    ventes.add(vente);
                }
            }
        }

        req.setAttribute("ventes", ventes);

        afficher("ventes", req, res);
    }
}