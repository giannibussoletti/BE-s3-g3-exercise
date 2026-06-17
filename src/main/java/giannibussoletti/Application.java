package giannibussoletti;

import giannibussoletti.dao.EventDAO;
import giannibussoletti.dao.LocationDAO;
import giannibussoletti.dao.ParticipationDAO;
import giannibussoletti.dao.PersonaDAO;
import giannibussoletti.entities.Event;
import giannibussoletti.entities.Location;
import giannibussoletti.entities.Participation;
import giannibussoletti.entities.Persona;
import giannibussoletti.enums.Confirmation;
import giannibussoletti.enums.EventType;
import giannibussoletti.enums.Gender;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("beu1s3g3expu");

    public static void main(String[] args) {
        EntityManager em = emf.createEntityManager();
        EventDAO eveDAO = new EventDAO(em);
        PersonaDAO perDAO = new PersonaDAO(em);
        LocationDAO locDAO = new LocationDAO(em);
        ParticipationDAO parDAO = new ParticipationDAO(em);

        Event eventOne = new Event("Sagra", LocalDate.of(2026, 11, 29), "Una sagra di paese", EventType.PUBLIC, 500);
        Persona personaOne = new Persona("Maria", "Antonietta", "ma@testa.it", LocalDate.of(1994, 02, 13), Gender.NON_BINARY);

        Event eventFromDB = eveDAO.findById("a18f9a97-d5e2-498b-9476-f30f321e1b31");
        Location locationOne = new Location(eventFromDB, "Tivoli");
        Persona personaFromDB = perDAO.findById("a3b893c9-a9c9-414f-bb00-cf0f7b1a3e52");

        Participation participationOne = new Participation(eventFromDB, personaFromDB, Confirmation.CONFIRMED);

//        perDAO.save(personaOne);
//        eveDAO.save(eventOne);
        locDAO.save(locationOne);
        parDAO.save(participationOne);
    }
}
