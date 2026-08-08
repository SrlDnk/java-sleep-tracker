package ru.yandex.practicum.sleeptracker.function;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepQuality;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CountSessionsFunctionTest {

    private final SleepingSession session1 = new SleepingSession(
            LocalDateTime.of(2025, 10, 1, 22, 15),
            LocalDateTime.of(2025, 10, 2, 8, 0),
            SleepQuality.GOOD
    );

    private final SleepingSession session2 = new SleepingSession(
            LocalDateTime.of(2025, 10, 2, 11, 30),
            LocalDateTime.of(2025, 10, 2, 15, 32),
            SleepQuality.NORMAL
    );

    private final SleepingSession session3 = new SleepingSession(
            LocalDateTime.of(2025, 10, 2, 18, 45),
            LocalDateTime.of(2025, 10, 3, 3, 15),
            SleepQuality.BAD
    );

    private final SleepingSession session4 = new SleepingSession(
            LocalDateTime.of(2025, 10, 4, 4, 45),
            LocalDateTime.of(2025, 10, 4, 11, 15),
            SleepQuality.BAD
    );

    private final List<SleepingSession> sessions =
            List.of(session1, session2, session3, session4);

    @DisplayName("Считает количество сессий сна")
    @Test
    void shouldCountSessions() {
        SleepAnalysisResult result = new CountSessionsFunction().apply(sessions);
        assertEquals(4L, result.getValue());
    }

    @DisplayName("Возвращает 0 для пустого списка")
    @Test
    void shouldReturnZeroForEmptyList() {
        List<SleepingSession> sessionsEmpty = List.of();
        SleepAnalysisResult result = new CountSessionsFunction().apply(sessionsEmpty);
        assertEquals(0L, result.getValue());
    }
}
