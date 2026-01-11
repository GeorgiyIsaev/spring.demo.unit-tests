package unittests.repositories;

import unittests.entities.Event;

public interface EventRepository {

    Event findEventById(long id);

    void saveEvent(Event event);
}
