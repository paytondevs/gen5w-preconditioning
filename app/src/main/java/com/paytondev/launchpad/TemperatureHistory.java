package com.paytondev.launchpad;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Display-only trace of successful reads. Gaps stay gaps; nothing is interpolated. */
final class TemperatureHistory {
    static final int CAPACITY = 200;
    static final long WINDOW_MS = 30 * 60 * 1000L;
    /** Idle background polling cadence when unbound and no session/schedule is active. */
    static final long IDLE_REFRESH_MS = 15_000L;
    /** Longer than three missed idle polls: draw a break instead of a line. */
    static final long GAP_MS = 3 * IDLE_REFRESH_MS + 5_000L;
    private static final String FORMAT = "v1";
    static final class Sample {
        final long at;
        final int minimumC;
        final Integer maximumC;
        Sample(long at, int minimumC, Integer maximumC) { this.at = at; this.minimumC = minimumC; this.maximumC = maximumC; }
    }
    /** Immutable copy for the UI thread. */
    static final class Trace {
        static final Trace EMPTY = new Trace(Collections.<Sample>emptyList(), -1);
        final List<Sample> samples;
        final long sessionStart;
        Trace(List<Sample> samples, long sessionStart) { this.samples = samples; this.sessionStart = sessionStart; }
        Sample latest() { return samples.isEmpty() ? null : samples.get(samples.size() - 1); }
    }
    private final Sample[] ring = new Sample[CAPACITY];
    private int head, size;
    private long sessionStart = -1;

    synchronized void add(long at, int minimumC, Integer maximumC) {
        // elapsedRealtime never runs backwards in one process; reject anything that does.
        if (size > 0 && at <= ring[(head + size - 1) % CAPACITY].at) return;
        if (maximumC != null && maximumC < minimumC) maximumC = null;
        ring[(head + size) % CAPACITY] = new Sample(at, minimumC, maximumC);
        if (size < CAPACITY) size++; else head = (head + 1) % CAPACITY;
    }
    synchronized void markSessionStart(long at) { sessionStart = at; }
    synchronized Trace copy(long now) {
        List<Sample> samples = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            Sample sample = ring[(head + i) % CAPACITY];
            if (now - sample.at <= WINDOW_MS) samples.add(sample);
        }
        return new Trace(Collections.unmodifiableList(samples), sessionStart >= 0 && now - sessionStart <= WINDOW_MS ? sessionStart : -1);
    }

    /** Compact wall-clock anchored snapshot so the 30-minute trace survives brief restarts. */
    synchronized String encode(long nowElapsed, long nowWall) {
        StringBuilder sb = new StringBuilder(512);
        long sessionWall = sessionStart >= 0 && nowElapsed - sessionStart <= WINDOW_MS
            ? nowWall - (nowElapsed - sessionStart) : -1L;
        sb.append(FORMAT).append('|').append(sessionWall).append('|');
        boolean first = true;
        for (int i = 0; i < size; i++) {
            Sample sample = ring[(head + i) % CAPACITY];
            long age = nowElapsed - sample.at;
            if (age < 0 || age > WINDOW_MS) continue;
            if (!first) sb.append(';');
            first = false;
            sb.append(nowWall - age).append(',').append(sample.minimumC).append(',')
                .append(sample.maximumC == null ? "-" : sample.maximumC.toString());
        }
        return sb.toString();
    }

    /** Restores valid samples within WINDOW_MS into an empty history. */
    synchronized void restore(String encoded, long nowElapsed, long nowWall) {
        if (encoded == null || encoded.isEmpty() || size > 0) return;
        String[] parts = encoded.split("\\|", 3);
        if (parts.length != 3 || !FORMAT.equals(parts[0])) return;
        try {
            long sessionWall = Long.parseLong(parts[1]);
            if (sessionWall > 0 && sessionWall <= nowWall + 5_000L && nowWall - sessionWall <= WINDOW_MS) {
                long restoredSession = nowElapsed - Math.max(0L, nowWall - sessionWall);
                if (restoredSession >= 0) sessionStart = restoredSession;
            }
        } catch (NumberFormatException ignored) { }
        if (parts[2].isEmpty()) return;
        String[] entries = parts[2].split(";");
        for (String entry : entries) {
            if (entry.isEmpty()) continue;
            String[] fields = entry.split(",", 3);
            if (fields.length != 3) continue;
            try {
                long wall = Long.parseLong(fields[0]);
                if (wall > nowWall + 5_000L) continue;
                long age = Math.max(0L, nowWall - wall);
                if (age > WINDOW_MS) continue;
                int minC = Integer.parseInt(fields[1]);
                if (minC < -40 || minC > 60) continue;
                Integer maxC = "-".equals(fields[2]) ? null : Integer.valueOf(fields[2]);
                if (maxC != null && (maxC < -40 || maxC > 60)) maxC = null;
                long at = nowElapsed - age;
                if (at >= 0) add(at, minC, maxC);
            } catch (NumberFormatException ignored) { }
        }
    }
}
