package com.habitjournal.habit_journal_api.domain;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class LogEntry {
    private LocalDateTime entryDate;
}
