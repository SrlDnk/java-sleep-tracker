package ru.yandex.practicum.sleeptracker.function;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SleeplessNightsFunction implements Function<List<SleepingSession>, SleepAnalysisResult> {

    private static final LocalTime NOON = LocalTime.of(12, 0);

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {

        long totalNights = totalNight(sessions);
        long sleptNights = sessions.stream()
                .filter(SleepingSession::isNightSession)
                .map(this::nightOf)
                .collect(Collectors.toSet())
                .size();
        return new SleepAnalysisResult("Количество бессонных ночей", totalNights - sleptNights);
    }

    private LocalDate nightOf(SleepingSession session) {
        LocalDate nightSession = session.getStartSleeping().toLocalDate();
        if (session.getStartSleeping().toLocalTime().isBefore(SleepingSession.NIGHT_END)) {
            return nightSession.minusDays(1);
        } else {
            return nightSession;
        }
    }

    private long totalNight(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return 0;
        }
        SleepingSession first = sessions.get(0);
        SleepingSession last = sessions.get(sessions.size() - 1);

        LocalDate firstNight;
        LocalDate lastNight;

        if (first.getStartSleeping().toLocalTime().isBefore(NOON)) {
            firstNight = first.getStartSleeping().toLocalDate().minusDays(1);
        } else {
            firstNight = first.getStartSleeping().toLocalDate();
        }

        if (last.getEndSleeping().toLocalTime().isBefore(NOON)) {
            lastNight = last.getEndSleeping().toLocalDate().minusDays(1);
        } else {
            lastNight = last.getEndSleeping().toLocalDate();
        }

        return Period.between(firstNight, lastNight).getDays() + 1;
    }
}
