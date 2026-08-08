package ru.yandex.practicum.sleeptracker;

public enum SleepType {
    OWL("сова"),
    LARK("жаворонок"),
    PIGEON("голубь");

    private final String title;

    SleepType(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }
}
