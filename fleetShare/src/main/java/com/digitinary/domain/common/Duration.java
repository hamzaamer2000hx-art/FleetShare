package com.digitinary.domain.common;

import java.util.concurrent.TimeUnit;

public class Duration {
    private final long minutes;

    public Duration(long minutes) {
        if (minutes < 0) {
            throw new IllegalArgumentException("Duration cannot be negative.");
        }
        this.minutes = minutes;
    }

    public long getMinutes() {
        return minutes;
    }

    public long toHours() {
        return minutes / 60;
    }

    public Duration add(Duration other) {
        return new Duration(this.minutes + other.minutes);
    }

    @Override
    public String toString() {
        return minutes + " min";
    }

}
