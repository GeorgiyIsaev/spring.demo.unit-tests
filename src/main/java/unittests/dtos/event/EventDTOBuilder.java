package unittests.dtos.event;

import unittests.entities.Event;

public interface EventDTOBuilder {
    EventDTO fromEvent(Event event);

    Event fromEventDTO(EventDTO eventDTO);
}
