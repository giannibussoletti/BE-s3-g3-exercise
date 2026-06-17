package giannibussoletti;

import giannibussoletti.dao.EventDAO;
import giannibussoletti.dao.LocationDAO;
import giannibussoletti.dao.PersonaDAO;
import giannibussoletti.entities.Event;
import giannibussoletti.entities.Location;
import giannibussoletti.entities.Persona;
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


        Event eventOne = new Event("Sagra", LocalDate.of(2026, 11, 29), "Una sagra di paese", EventType.PUBLIC, 500);
        Persona personaOne = new Persona("Maria", "Antonietta", "ma@testa.it", LocalDate.of(1994, 02, 13), Gender.NON_BINARY);
        Event eventFromDB = eveDAO.findById("9128a343-2988-4a29-b306-7205fd986cae");
        Location locationOne = new Location(eventFromDB, "Tivoli");

//        perDAO.save(personaOne);
        locDAO.save(locationOne);
//        eveDAO.save(eventOne);
    }
}
