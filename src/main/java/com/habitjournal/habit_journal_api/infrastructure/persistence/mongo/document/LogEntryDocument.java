package com.habitjournal.habit_journal_api.infrastructure.persistence.mongo.document;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class LogEntryDocument {
    private LocalDateTime entryDate;
}
