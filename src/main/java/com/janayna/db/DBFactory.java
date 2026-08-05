package com.janayna.db;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DBFactory {

    private static final EntityManagerFactory emf = 
        Persistence.createEntityManagerFactory("cursos_pweb1"); // Mesma string do persistence.xml
        
        public static EntityManager criarEntityManager() {
        return emf.createEntityManager();
    }
        public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void fechar() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
