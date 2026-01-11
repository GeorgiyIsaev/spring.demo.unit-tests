package unittests.services;

import unittests.entities.Event;

public interface EventService {

    Event findEvent(long id);

    void saveEvent(Event event);
}
