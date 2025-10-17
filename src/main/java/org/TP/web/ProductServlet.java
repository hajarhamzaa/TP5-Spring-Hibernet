package org.TP.web;

import entities.Product;
import metier.ProductDaoImpl;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/add-product")
public class ProductServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        double price = Double.parseDouble(req.getParameter("price"));

        // Charger Spring
        var context = new AnnotationConfigApplicationContext(HibernateConfig.class);
        var productDao = context.getBean(ProductDaoImpl.class);

        Product p = new Product();
        p.setName(name);
        p.setPrice(price);
        productDao.create(p);

        // Réponse HTML
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h2> Produit ajouté : " + name + "</h2>");
        out.println("<a href='/'>Retour</a>");
    }
}
