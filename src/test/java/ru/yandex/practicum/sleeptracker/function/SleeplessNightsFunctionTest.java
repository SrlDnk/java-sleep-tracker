package ru.yandex.practicum.sleeptracker.function;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepQuality;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SleeplessNightsFunctionTest {

    @DisplayName("Считает количество бессонных ночей")
    @Test
    void shouldCountSleeplessNights() {
        List<SleepingSession> nightSessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 7, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 4, 3, 0),
                        LocalDateTime.of(2025, 10, 4, 11, 0),
                        SleepQuality.NORMAL),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 5, 23, 0),
                        LocalDateTime.of(2025, 10, 6, 7, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 7, 5, 0),
                        LocalDateTime.of(2025, 10, 7, 13, 0),
                        SleepQuality.NORMAL)
        );
        SleepAnalysisResult result = new SleeplessNightsFunction().apply(nightSessions);
        assertEquals(2L, result.getValue());
    }

    @DisplayName("Считает одну ночь с двумя сессиями")
    @Test
    void shouldCountNightWithTwoSessionsOnce() {
        List<SleepingSession> oneNightSession = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 2, 10),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 3, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD)
        );
        SleepAnalysisResult result = new SleeplessNightsFunction().apply(oneNightSession);
        assertEquals(0L, result.getValue());
    }

    @DisplayName("Считает ночи на границе месяцев")
    @Test
    void shouldHandleMonthBoundary() {
        List<SleepingSession> crossMonthSessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 31, 23, 0),
                        LocalDateTime.of(2025, 11, 1, 8, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 11, 1, 23, 0),
                        LocalDateTime.of(2025, 11, 2, 7, 0),
                        SleepQuality.GOOD)
        );
        SleepAnalysisResult result = new SleeplessNightsFunction().apply(crossMonthSessions);
        assertEquals(0L, result.getValue());
    }

    @DisplayName("Не считает дневные сессии ночным сном")
    @Test
    void shouldIgnoreDaytimeSessions() {
        List<SleepingSession> daytimeOnlySessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 13, 0),
                        LocalDateTime.of(2025, 10, 1, 21, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 11, 0),
                        LocalDateTime.of(2025, 10, 2, 18, 0),
                        SleepQuality.GOOD)
        );
        SleepAnalysisResult result = new SleeplessNightsFunction().apply(daytimeOnlySessions);
        assertEquals(2L, result.getValue());
    }
}
