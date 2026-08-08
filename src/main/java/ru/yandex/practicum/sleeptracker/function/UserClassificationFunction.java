package ru.yandex.practicum.sleeptracker.function;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepType;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalTime;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UserClassificationFunction implements Function<List<SleepingSession>, SleepAnalysisResult> {

    private static final LocalTime OWL_BEDTIME = LocalTime.of(23, 0);
    private static final LocalTime OWL_WAKE_TIME = LocalTime.of(9, 0);
    private static final LocalTime LARK_BEDTIME = LocalTime.of(22, 0);
    private static final LocalTime LARK_WAKE_TIME = LocalTime.of(7, 0);

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        SleepType sleepType;
        List<SleepingSession> nightSessions = sessions.stream()
                .filter(SleepingSession::isNightSession)
                .collect(Collectors.toList());
        long owls = nightSessions.stream()
                .filter(session -> typeOf(session) == SleepType.OWL)
                .count();
        long larks = nightSessions.stream()
                .filter(session -> typeOf(session) == SleepType.LARK)
                .count();
        long pigeons = nightSessions.stream()
                .filter(session -> typeOf(session) == SleepType.PIGEON)
                .count();
        if (owls > larks && owls > pigeons) {
            sleepType = SleepType.OWL;
        } else if (larks > owls && larks > pigeons) {
            sleepType = SleepType.LARK;
        } else {
            sleepType = SleepType.PIGEON;
        }

        return new SleepAnalysisResult("Ваш хронотип", sleepType);
    }

    private SleepType typeOf(SleepingSession session) {
        if (session.getStartSleeping().toLocalTime().isAfter(OWL_BEDTIME) &&
                session.getEndSleeping().toLocalTime().isAfter(OWL_WAKE_TIME)) {
            return SleepType.OWL;
        } else if (session.getStartSleeping().toLocalTime().isBefore(LARK_BEDTIME)
                && session.getEndSleeping().toLocalTime().isBefore(LARK_WAKE_TIME)) {
            return SleepType.LARK;
        } else {
            return SleepType.PIGEON;
        }
    }
}
