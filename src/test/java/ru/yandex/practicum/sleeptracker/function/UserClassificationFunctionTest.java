package ru.yandex.practicum.sleeptracker.function;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepQuality;
import ru.yandex.practicum.sleeptracker.SleepType;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserClassificationFunctionTest {

    @DisplayName("Относит пользователя к совам")
    @Test
    void shouldClassifyAsOwl() {
        List<SleepingSession> owlSleepSession = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 30),
                        LocalDateTime.of(2025, 10, 2, 10, 0),
                        SleepQuality.GOOD)
        );
        SleepAnalysisResult result = new UserClassificationFunction().apply(owlSleepSession);
        assertEquals(SleepType.OWL, result.getValue());
    }

    @DisplayName("Относит пользователя к жаворонкам")
    @Test
    void shouldClassifyAsLark() {
        List<SleepingSession> larkSleepSession = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 21, 40),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.GOOD)
        );
        SleepAnalysisResult result = new UserClassificationFunction().apply(larkSleepSession);
        assertEquals(SleepType.LARK, result.getValue());
    }

    @DisplayName("Относит пользователя к голубям")
    @Test
    void shouldClassifyAsPigeon() {
        List<SleepingSession> pigeonSleepSession = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD)
        );
        SleepAnalysisResult result = new UserClassificationFunction().apply(pigeonSleepSession);
        assertEquals(SleepType.PIGEON, result.getValue());
    }

    @DisplayName("При равенстве сов и жаворонков должно возвращать голубя")
    @Test
    void shouldReturnPigeonWhenTie() {
        List<SleepingSession> sleepSession = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 21, 40),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 10),
                        LocalDateTime.of(2025, 10, 3, 10, 0),
                        SleepQuality.GOOD)
        );
        SleepAnalysisResult result = new UserClassificationFunction().apply(sleepSession);
        assertEquals(SleepType.PIGEON, result.getValue());
    }
}
