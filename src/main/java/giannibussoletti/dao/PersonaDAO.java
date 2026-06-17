package giannibussoletti.dao;

import giannibussoletti.entities.Persona;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class PersonaDAO {

    private final EntityManager em;

    public PersonaDAO(EntityManager em) {
        this.em = em;
    }

    public void save(Persona newPersona) {
        EntityTransaction transaction = this.em.getTransaction();
        transaction.begin();
        this.em.persist(newPersona);
        transaction.commit();
        System.out.println("Persona aggiunta correttamente");
    }
}
