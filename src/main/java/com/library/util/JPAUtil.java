package com.library.util;

import jakarta.persistence.*;

public class JPAUtil {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("libraryPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}