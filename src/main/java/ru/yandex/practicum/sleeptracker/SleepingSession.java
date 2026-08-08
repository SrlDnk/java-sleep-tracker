package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class SleepingSession {

    public static final LocalTime NIGHT_END = LocalTime.of(6, 0);
    private LocalDateTime startSleeping;
    private LocalDateTime endSleeping;
    private SleepQuality sleepQuality;
    private Duration sleepTime;

    public SleepingSession(LocalDateTime startSleeping, LocalDateTime endSleeping, SleepQuality sleepQuality) {
        this.startSleeping = startSleeping;
        this.endSleeping = endSleeping;
        this.sleepQuality = sleepQuality;
        sleepTime = Duration.between(startSleeping, endSleeping);
    }

    public LocalDateTime getStartSleeping() {
        return startSleeping;
    }

    public LocalDateTime getEndSleeping() {
        return endSleeping;
    }

    public SleepQuality getSleepQuality() {
        return sleepQuality;
    }

    public Duration getSleepTime() {
        return sleepTime;
    }

    public boolean isNightSession() {
        if (!startSleeping.toLocalDate().equals(endSleeping.toLocalDate())) {
            return true;
        } else {
            return startSleeping.toLocalTime().isBefore(NIGHT_END);
        }
    }
}
