package giannibussoletti.entities;

import giannibussoletti.enums.EventType;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue
    @Column(name = "event_id")
    private UUID id;

    @Column(name = "event_name", nullable = false)
    private String name;

    @Column(name = "event_date", nullable = false)
    private LocalDate date;

    @Column(name = "event_description", nullable = false)
    private String description;

    @Column(name = "event_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private EventType eventType;

    @Column(name = "event_max_guest", nullable = false)
    private int numMaxGuest;

    @OneToMany(mappedBy = "eventId")
    private List<Location> locationList;


    public Event(String name, LocalDate date, String description, EventType eventType, int numMaxGuest) {
        this.name = name;
        this.date = date;
        this.description = description;
        this.eventType = eventType;
        this.numMaxGuest = numMaxGuest;
    }

    public Event() {
    }

    public UUID getId() {
        return id;
    }
}

