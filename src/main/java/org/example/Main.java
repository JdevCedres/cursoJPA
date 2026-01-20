package org.example;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        System.out.println("Arrancando JPA...");
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("cursoJPA");
        System.out.println("Conectado correctamente");
        emf.close();
    }
}


