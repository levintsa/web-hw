package ru.itmo.wp.model.service;

import com.google.common.base.Strings;
import com.google.common.hash.Hashing;
import ru.itmo.wp.model.domain.Event;
import ru.itmo.wp.model.domain.User;
import ru.itmo.wp.model.exception.ValidationException;
import ru.itmo.wp.model.repository.EventRepository;
import ru.itmo.wp.model.repository.impl.EventRepositoryImpl;

import java.nio.charset.StandardCharsets;
import java.util.List;

public class EventService {

    private final EventRepository eventRepository = new EventRepositoryImpl();

    public void save(Event event) {
        eventRepository.save(event);
    }


}