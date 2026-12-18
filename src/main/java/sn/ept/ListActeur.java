package sn.ept;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sn.ept.entities.Actor;

import java.util.List;
import java.util.Map;

public class ListActeur {
    public static void main(String[] args) {
        String motDePasse = System.getenv("DB_PASSWORD");
        if (motDePasse == null) {
            System.err.println("Definissez la variable DB_PASSWORD");
            return;
        }

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(
                "TestJpaPU", Map.of("jakarta.persistence.jdbc.password", motDePasse));
             EntityManager em = emf.createEntityManager()) {

            List<Actor> acteurs = em.createQuery(
                            "SELECT a FROM Actor a ORDER BY a.lastName, a.firstName", Actor.class)
                    .getResultList();

            for (Actor a : acteurs) {
                System.out.println(a.getId() + " - " + a.getFirstName() + " " + a.getLastName());
            }
            System.out.println("Nombre d'acteurs : " + acteurs.size());
        }
    }
}