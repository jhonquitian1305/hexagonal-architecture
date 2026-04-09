package com.habitjournal.habit_journal_api.application;

import com.habitjournal.habit_journal_api.application.exceptions.DuplicateHabitException;
import com.habitjournal.habit_journal_api.application.exceptions.HabitNotFoundException;
import com.habitjournal.habit_journal_api.domain.Habit;
import com.habitjournal.habit_journal_api.domain.ports.in.CreateHabitUseCase;
import com.habitjournal.habit_journal_api.domain.ports.in.RetrieveHabitsUseCase;
import com.habitjournal.habit_journal_api.domain.ports.out.GamificationPort;
import com.habitjournal.habit_journal_api.domain.ports.out.HabitRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class HabitService implements CreateHabitUseCase, RetrieveHabitsUseCase {

    private final HabitRepositoryPort habitRepositoryPort;
    private final GamificationPort gamificationPort;

    @Override
    public Habit create(Habit habit) {

        this.habitRepositoryPort.findByName(habit.getName()).ifPresent(
                existing -> {
                    throw new DuplicateHabitException(habit.getName());
                }
        );

        if(!habit.hasValidName()){
            throw new IllegalArgumentException("El nombre del hábito no cumple con las reglas de negocio.");
        }
        Habit savedHabit = this.habitRepositoryPort.save(habit);

        this.gamificationPort.notifyHabitCreation(1L, savedHabit.getId());

        return savedHabit;
    }

    @Override
    public List<Habit> getAll() {
        return this.habitRepositoryPort.findAll();
    }

    @Override
    public Habit getById(String id) {
        return this.habitRepositoryPort.findById(id).orElseThrow(
                () -> new HabitNotFoundException(id)
        );
    }
}
