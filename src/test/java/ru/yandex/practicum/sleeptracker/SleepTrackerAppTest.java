package ru.yandex.practicum.sleeptracker;


import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.function.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SleepTrackerAppTest {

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

    @Test
    void shouldCountSessions() {
        SleepAnalysisResult result = new CountSessionsFunction().apply(sessions);
        assertEquals(4L, result.getValue());
    }

    @Test
    void shouldReturnZeroForEmptyList() {
        List<SleepingSession> sessionsEmpty = List.of();
        SleepAnalysisResult result = new CountSessionsFunction().apply(sessionsEmpty);
        assertEquals(0L, result.getValue());
    }

    @Test
    void shouldFindMinDuration() {
        SleepAnalysisResult result = new MinDurationFunction().apply(sessions);
        assertEquals(242L, result.getValue());
    }

    @Test
    void shouldReturnDurationOfSingleSessionForMin() {
        List<SleepingSession> singleSession = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 15),
                        LocalDateTime.of(2025, 10, 2, 4, 30),
                        SleepQuality.GOOD
                )
        );
        SleepAnalysisResult result = new MinDurationFunction().apply(singleSession);
        assertEquals(315L, result.getValue());
    }

    @Test
    void shouldFindMaxDuration() {
        SleepAnalysisResult result = new MaxDurationFunction().apply(sessions);
        assertEquals(585L, result.getValue());
    }

    @Test
    void shouldReturnDurationOfSingleSessionForMax() {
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

    @Test
    void shouldCalculateAverageDuration() {
        SleepAnalysisResult result = new AverageDurationFunction().apply(sessions);
        assertEquals(432L, result.getValue());
    }

    @Test
    void shouldCalculateFractionalAverage() {
        List<SleepingSession> otherSession = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 21, 11),
                        LocalDateTime.of(2025, 10, 2, 4, 42),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 48),
                        LocalDateTime.of(2025, 10, 3, 7, 53),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 3, 23, 59),
                        LocalDateTime.of(2025, 10, 4, 5, 3),
                        SleepQuality.GOOD)
        );
        SleepAnalysisResult result = new AverageDurationFunction().apply(otherSession);
        assertEquals(413L, result.getValue());
    }

    @Test
    void shouldCountOnlyBadSessions() {
        SleepAnalysisResult result = new CountBadSleepFunction().apply(sessions);
        assertEquals(2L, result.getValue());
    }

    @Test
    void shouldReturnZeroWhenNoBadSessions() {
        List<SleepingSession> noBadSessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 21, 11),
                        LocalDateTime.of(2025, 10, 2, 4, 42),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 48),
                        LocalDateTime.of(2025, 10, 3, 7, 53),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 3, 23, 59),
                        LocalDateTime.of(2025, 10, 4, 5, 2),
                        SleepQuality.GOOD)
        );
        SleepAnalysisResult result = new CountBadSleepFunction().apply(noBadSessions);
        assertEquals(0L, result.getValue());
    }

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