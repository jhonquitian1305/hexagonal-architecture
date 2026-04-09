package com.habitjournal.habit_journal_api.infrastructure.persistence.jpa;

import com.habitjournal.habit_journal_api.domain.Habit;
import com.habitjournal.habit_journal_api.domain.ports.out.HabitRepositoryPort;
import com.habitjournal.habit_journal_api.infrastructure.persistence.jpa.entity.HabitEntity;
import com.habitjournal.habit_journal_api.infrastructure.persistence.jpa.repository.HabitJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Component
public class HabitJpaAdapter implements HabitRepositoryPort {

    private final HabitJpaRepository habitJpaRepository;
    private final HabitJpaMapper mapper;

    @Override
    public Habit save(Habit habit) {

        HabitEntity habitEntity = this.mapper.toEntity(habit);

        return this.mapper.toDomain(this.habitJpaRepository.save(habitEntity));
    }

    @Override
    public Optional<Habit> findByName(String name) {
        return this.habitJpaRepository.findByName(name).map(this.mapper::toDomain);
    }

    @Override
    public List<Habit> findAll() {
        return this.habitJpaRepository.findAll().stream()
                .map(this.mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Habit> findById(String id) {
        return this.habitJpaRepository.findById(id).map(this.mapper::toDomain);
    }
}

