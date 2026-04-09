package com.habitjournal.habit_journal_api.infrastructure.persistence.mongo;

import com.habitjournal.habit_journal_api.common.IdGenerator;
import com.habitjournal.habit_journal_api.domain.Habit;
import com.habitjournal.habit_journal_api.domain.ports.out.HabitRepositoryPort;
import com.habitjournal.habit_journal_api.infrastructure.persistence.mongo.document.HabitDocument;
import com.habitjournal.habit_journal_api.infrastructure.persistence.mongo.repository.HabitMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class HabitMongoAdapter implements HabitRepositoryPort {
    private final HabitMongoRepository mongoRepository;
    private final HabitMongoMapper mapper;

    @Override
    public Habit save(Habit habit) {
        HabitDocument document = mapper.toDocument(habit);

        if(document.getId() == null){
            document.setId(IdGenerator.nextId());
        }

        HabitDocument savedDoc = this.mongoRepository.save(document);
        return this.mapper.toDomain(savedDoc);
    }

    @Override
    public Optional<Habit> findByName(String name) {
        return this.mongoRepository.findByName(name).map(this.mapper::toDomain);
    }

    @Override
    public List<Habit> findAll() {
        return this.mongoRepository.findAll().stream().map(this.mapper::toDomain).toList();
    }

    @Override
    public Optional<Habit> findById(String id) {
        return this.mongoRepository.findById(id).map(this.mapper::toDomain);
    }
}
