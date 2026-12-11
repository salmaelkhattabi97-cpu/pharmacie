package com.pharmacie.web;

import com.pharmacie.config.AppContext;
import com.pharmacie.config.DatabaseConfig;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent e) {
        e.getServletContext().setAttribute("app", new AppContext(DatabaseConfig.getDataSource()));
    }
}
