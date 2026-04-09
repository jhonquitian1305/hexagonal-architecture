package com.habitjournal.habit_journal_api.infrastructure.web.controller;

import com.habitjournal.habit_journal_api.domain.Habit;
import com.habitjournal.habit_journal_api.domain.ports.in.CreateHabitUseCase;
import com.habitjournal.habit_journal_api.domain.ports.in.RetrieveHabitsUseCase;
import com.habitjournal.habit_journal_api.infrastructure.web.controller.dto.HabitDTOMapper;
import com.habitjournal.habit_journal_api.infrastructure.web.controller.dto.HabitRequestDTO;
import com.habitjournal.habit_journal_api.infrastructure.web.controller.dto.HabitResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/habits")
@RequiredArgsConstructor
public class HabitController {
    private final CreateHabitUseCase createHabitUseCase;
    private final RetrieveHabitsUseCase retrieveHabitsUseCase;
    private final HabitDTOMapper habitDTOMapper;

    @PostMapping
    public ResponseEntity<HabitResponseDTO> createNew(@Valid @RequestBody HabitRequestDTO requestDTO){
        Habit domainHabit = this.habitDTOMapper.toDomain(requestDTO);
        Habit createdHabit = this.createHabitUseCase.create(domainHabit);

        return new ResponseEntity<>(this.habitDTOMapper.toResponse(createdHabit), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<HabitResponseDTO>> getAll(){
        List<HabitResponseDTO> allHabits = this.retrieveHabitsUseCase.getAll().stream().map(this.habitDTOMapper::toResponse).toList();
        return new ResponseEntity<>(allHabits, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HabitResponseDTO> getById(@PathVariable String id){
        Habit habit = this.retrieveHabitsUseCase.getById(id);

        return new ResponseEntity<>(this.habitDTOMapper.toResponse(habit), HttpStatus.OK);
    }
}
