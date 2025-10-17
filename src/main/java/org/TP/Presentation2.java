package org.TP;

import entities.Product;
import metier.ProductDaoImpl; // ← Import de l'implémentation concrète
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        //  Utilise ProductDaoImpl.class au lieu de IDao.class
        ProductDaoImpl productDao = context.getBean(ProductDaoImpl.class);

        Product product = new Product();
        product.setName("Produit 1");
        product.setPrice(100.0);

        productDao.create(product);

        System.out.println(" Produit sauvegardé : " + product.getName());
    }
}
