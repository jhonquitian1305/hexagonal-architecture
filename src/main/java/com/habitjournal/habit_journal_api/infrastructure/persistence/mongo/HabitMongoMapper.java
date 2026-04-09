package com.habitjournal.habit_journal_api.infrastructure.persistence.mongo;

import com.habitjournal.habit_journal_api.domain.Habit;
import com.habitjournal.habit_journal_api.domain.LogEntry;
import com.habitjournal.habit_journal_api.infrastructure.persistence.mongo.document.HabitDocument;
import com.habitjournal.habit_journal_api.infrastructure.persistence.mongo.document.LogEntryDocument;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class HabitMongoMapper {

    public HabitDocument toDocument(Habit domain){
        HabitDocument document = new HabitDocument();
        document.setId(domain.getId());
        document.setName(domain.getName());

        if(domain.getLogEntries() != null){
            List<LogEntryDocument> logs = domain.getLogEntries().stream().map(log -> {
                LogEntryDocument logEntryDocument = new LogEntryDocument();
                logEntryDocument.setEntryDate(log.getEntryDate());
                return logEntryDocument;
            }).collect(Collectors.toList());
            document.setLogEntries(logs);
        }

        return document;
    }

    public Habit toDomain(HabitDocument document){
        Habit domain = new Habit();
        domain.setId(document.getId());
        domain.setName(document.getName());

        if(document.getLogEntries() != null){
            List<LogEntry> logs = document.getLogEntries().stream().map(logEntity -> {
                LogEntry log = new LogEntry();
                log.setEntryDate(logEntity.getEntryDate());
                return log;
            }).collect(Collectors.toList());
            domain.setLogEntries(logs);
        } else {
            domain.setLogEntries(new ArrayList<>());
        }

        return domain;
    }
}
