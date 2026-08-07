package ru.yandex.practicum.sleeptracker;

import ru.yandex.practicum.sleeptracker.function.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class SleepTrackerApp {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Укажите путь к файлу с логом");
            return;
        }
        List<SleepingSession> sessions;
        try {
            sessions = SleepingSessionLoader.createSleepingSession(args[0]);
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл: " + e.getMessage());
            return;
        }
        List<Function<List<SleepingSession>, SleepAnalysisResult>> functions = new ArrayList<>();
        functions.add(new CountSessionsFunction());
        functions.add(new MinDurationFunction());
        functions.add(new MaxDurationFunction());
        functions.add(new AverageDurationFunction());
        functions.add(new CountBadSleepFunction());
        functions.add(new SleeplessNightsFunction());
        functions.add(new UserClassificationFunction());

        functions.stream()
                .map(function -> function.apply(sessions))
                .forEach(System.out::println);
    }
}