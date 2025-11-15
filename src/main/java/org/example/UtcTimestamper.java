package org.example;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;

public class UtcTimestamper implements Timestamper{

    private static final ZoneId zoneId = ZoneOffset.UTC;

    @Override
    public Timestamp toTimestamp(LocalDateTime localDateTime) {
        Instant time = localDateTime.atZone(zoneId).toInstant();
        System.out.println("UtcTimestamper");
        return Timestamp.from(time);
    }
}
