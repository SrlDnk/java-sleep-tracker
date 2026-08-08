package ru.yandex.practicum.sleeptracker.function;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepQuality;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MaxDurationFunctionTest {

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

    @DisplayName("Находит максимальную продолжительность сессии")
    @Test
    void shouldFindMaxDuration() {
        SleepAnalysisResult result = new MaxDurationFunction().apply(sessions);
        assertEquals(585L, result.getValue());
    }

    @DisplayName("Возвращает максимальную длительность единственной сессии")
    @Test
    void shouldReturnDurationOfSingleSession() {
        List<SleepingSession> singleSession = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 15),
                        LocalDateTime.of(2025, 10, 2, 4, 30),
                        SleepQuality.GOOD
                )
        );
        SleepAnalysisResult result = new MaxDurationFunction().apply(singleSession);
        assertEquals(315L, result.getValue());
    }
}
