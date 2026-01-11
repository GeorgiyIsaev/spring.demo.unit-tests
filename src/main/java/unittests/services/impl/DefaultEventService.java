package unittests.services.impl;

import org.springframework.stereotype.Service;
import unittests.entities.Event;
import unittests.repositories.EventRepository;
import unittests.services.EventService;

@Service
public class DefaultEventService implements EventService {

    private final EventRepository eventRepository;

    public DefaultEventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public Event findEvent(long id) {
        return eventRepository.findEventById(id);
    }

    @Override
    public void saveEvent(Event event) {
        eventRepository.saveEvent(event);
    }
}
