import jakarta.persistence.*;
import modelo.Location;
import modelo.Origin;
import modelo.Personaje;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("rickandmortyPU");
        EntityManager em = emf.createEntityManager();

        EntityTransaction tx = em.getTransaction();
        Personaje nuevoPersonaje = new Personaje();

        try {
            tx.begin();

            System.out.println("\n--- CREATE - generamos un nuevo personaje de Rick and Morty ---");
            Origin origin = new Origin();
            Location location = new Location();

            nuevoPersonaje.setId(21);
            nuevoPersonaje.setName("Aqua Morty");
            nuevoPersonaje.setStatus("unknown");
            nuevoPersonaje.setSpecies("Humanoid");
            nuevoPersonaje.setType("Fish-Person");
            nuevoPersonaje.setGender("Male");

            origin.setName("Signus 5 Expanse");
            origin.setUrl("https://rickandmortyapi.com/api/location/24");
            origin.setPersonaje(nuevoPersonaje);

            location.setName("Signus 5 Expanse");
            location.setUrl("https://rickandmortyapi.com/api/location/24");
            location.setPersonaje(nuevoPersonaje);

            nuevoPersonaje.setOrigin(origin);
            nuevoPersonaje.setLocation(location);
            em.persist(nuevoPersonaje);


            System.out.println("Nuevo personaje de Rick and Morty: " + nuevoPersonaje.getName()
                    + " (" + nuevoPersonaje.getSpecies() + ")");

            tx.commit();

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }

            List<Personaje> personajes = em.createQuery("select p from Personaje p", Personaje.class).getResultList();
            personajes.forEach(System.out::println);

        tx = em.getTransaction();
        try {
            tx.begin();

            nuevoPersonaje.setName("MODIFICADO Aqua Morty");
            em.merge(nuevoPersonaje);
            System.out.println("\nPersonaje actualizado (merge): " + nuevoPersonaje.getName());

            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }


        List<Personaje> personajes1 = em.createQuery("select p from Personaje p", Personaje.class).getResultList();
        personajes1.forEach(System.out::println);

        tx = em.getTransaction();
        try {
            tx.begin();
            em.remove(nuevoPersonaje);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        }

        List<Personaje> personajes2= em.createQuery("select p from Personaje p", Personaje.class).getResultList();
        personajes2.forEach(System.out::println);

        em.close();
        emf.close();
    }
}