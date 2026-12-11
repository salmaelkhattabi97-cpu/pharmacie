package com.pharmacie.web;

import com.pharmacie.config.AppContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public abstract class BaseServlet extends HttpServlet {

    protected AppContext app() {
        return (AppContext) getServletContext().getAttribute("app");
    }

    protected void afficher(String vue, HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/" + vue + ".jsp").forward(req, res);
    }
}
